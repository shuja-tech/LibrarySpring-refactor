package com.library.datastructures;

import java.util.ArrayList;
import java.util.List;

public class BinarySearchTree<T extends Comparable<T>> {
    private Node<T> root;
    private int size;
    
    private static class Node<T> {
        T data;
        Node<T> left;
        Node<T> right;
        
        Node(T data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }
    
    public BinarySearchTree() {
        this.root = null;
        this.size = 0;
    }
    
    public void insert(T data) {
        InsertResult result = insertRec(root, data);
        root = result.node;
        if (result.inserted) {
            size++;
        }
    }
    
    private InsertResult insertRec(Node<T> node, T data) {
        if (node == null) {
            return new InsertResult(new Node<>(data), true);
        }
        
        int cmp = data.compareTo(node.data);
        
        if (cmp < 0) {
            InsertResult result = insertRec(node.left, data);
            node.left = result.node;
            return new InsertResult(node, result.inserted);
        } else if (cmp > 0) {
            InsertResult result = insertRec(node.right, data);
            node.right = result.node;
            return new InsertResult(node, result.inserted);
        }
        
        return new InsertResult(node, false);
    }
    
    private static class InsertResult {
        Node node;
        boolean inserted;
        
        InsertResult(Node node, boolean inserted) {
            this.node = node;
            this.inserted = inserted;
        }
    }
    
    public T search(T data) {
        return searchRec(root, data);
    }
    
    private T searchRec(Node<T> node, T data) {
        if (node == null) {
            return null;
        }
        
        int cmp = data.compareTo(node.data);
        
        if (cmp == 0) {
            return node.data;
        } else if (cmp < 0) {
            return searchRec(node.left, data);
        } else {
            return searchRec(node.right, data);
        }
    }
    
    public List<T> searchByPrefix(String prefix) {
        List<T> results = new ArrayList<>();
        searchByPrefixRec(root, prefix.toLowerCase(), results);
        return results;
    }
    
    private void searchByPrefixRec(Node<T> node, String prefix, List<T> results) {
        if (node == null) {
            return;
        }
        
        String nodeStr = node.data.toString().toLowerCase();
        if (nodeStr.startsWith(prefix)) {
            results.add(node.data);
        }
        
        searchByPrefixRec(node.left, prefix, results);
        searchByPrefixRec(node.right, prefix, results);
    }
    
    public void delete(T data) {
        DeleteResult result = deleteRec(root, data);
        root = result.node;
        if (result.deleted) {
            size--;
        }
    }
    
    private DeleteResult deleteRec(Node<T> node, T data) {
        if (node == null) {
            return new DeleteResult(null, false);
        }
        
        int cmp = data.compareTo(node.data);
        
        if (cmp < 0) {
            DeleteResult result = deleteRec(node.left, data);
            node.left = result.node;
            return new DeleteResult(node, result.deleted);
        } else if (cmp > 0) {
            DeleteResult result = deleteRec(node.right, data);
            node.right = result.node;
            return new DeleteResult(node, result.deleted);
        } else {
            if (node.left == null) {
                return new DeleteResult(node.right, true);
            } else if (node.right == null) {
                return new DeleteResult(node.left, true);
            }
            
            node.data = findMin(node.right);
            DeleteResult result = deleteRec(node.right, node.data);
            node.right = result.node;
            return new DeleteResult(node, true);
        }
    }
    
    private static class DeleteResult {
        Node node;
        boolean deleted;
        
        DeleteResult(Node node, boolean deleted) {
            this.node = node;
            this.deleted = deleted;
        }
    }
    
    private T findMin(Node<T> node) {
        while (node.left != null) {
            node = node.left;
        }
        return node.data;
    }
    
    public List<T> inOrderTraversal() {
        List<T> result = new ArrayList<>();
        inOrderRec(root, result);
        return result;
    }
    
    private void inOrderRec(Node<T> node, List<T> result) {
        if (node != null) {
            inOrderRec(node.left, result);
            result.add(node.data);
            inOrderRec(node.right, result);
        }
    }
    
    public int size() {
        return size;
    }
    
    public boolean isEmpty() {
        return root == null;
    }
}
