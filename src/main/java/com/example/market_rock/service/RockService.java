
package com.example.market_rock.service;

import com.example.market_rock.dto.IndexDto;
import com.example.market_rock.dto.PostDto;
import com.example.market_rock.dto.swingStockDto.SwingStockDto;
import com.google.cloud.firestore.FieldValue;
import com.google.cloud.firestore.Firestore;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class RockService {

    // firebase
    private final Firestore db;
    public RockService(Firestore db) {
        this.db = db;
    }

    // add swing stock
    public ResponseEntity<?> addSwingStock(SwingStockDto swingStockDto) throws Exception {
        swingStockDto.setCreatedAt(FieldValue.serverTimestamp());
        db.collection("swingstocks").add(swingStockDto).get();
        return ResponseEntity.ok().body("success");
    }

    // add indexPrice
    public ResponseEntity<?> addIndexPrice(IndexDto indexDto) throws Exception {
        indexDto.setCreatedAt(FieldValue.serverTimestamp());
        db.collection("indexPrice").add(indexDto).get();
        return ResponseEntity.ok().body("success");
    }

    // add post
    public ResponseEntity<?> addPost(PostDto postDto) throws Exception {
        postDto.setCreatedAt(FieldValue.serverTimestamp());
        db.collection("post").add(postDto).get();
        return ResponseEntity.ok().body("success");
    }

    // end

}
