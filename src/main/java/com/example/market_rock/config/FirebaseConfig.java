
package com.example.market_rock.config;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

@Configuration
public class FirebaseConfig {

    @Bean
    public FirebaseApp firebaseApp() throws IOException {

        String credentialsPath =
                System.getenv("FIREBASE_CREDENTIALS_PATH");

        InputStream serviceAccount;

        if (credentialsPath != null && !credentialsPath.isBlank()) {

            // Render: Load credentials from Secret File
            serviceAccount = Files.newInputStream(
                    Path.of(credentialsPath)
            );

        } else {

            // Local: Load credentials from resources
            serviceAccount = getClass()
                    .getClassLoader()
                    .getResourceAsStream(
                            "market-rock-1-firebase-adminsdk.json"
                    );
        }

        if (serviceAccount == null) {
            throw new IOException(
                    "Firebase service account credentials not found!"
            );
        }

        try (InputStream input = serviceAccount) {

            FirebaseOptions options = FirebaseOptions.builder()
                    .setCredentials(
                            GoogleCredentials.fromStream(input)
                    )
                    .build();

            return FirebaseApp.initializeApp(options);
        }
    }

    @Bean
    public Firestore firestore(FirebaseApp firebaseApp) {
        return FirestoreClient.getFirestore(firebaseApp);
    }
}
