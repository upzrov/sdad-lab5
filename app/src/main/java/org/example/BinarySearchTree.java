package org.example;

import java.util.LinkedList;
import java.util.Queue;

public class BinarySearchTree {
    private class Node {
        Student student;
        Node left;
        Node right;

        Node(Student student) {
            this.student = student;
        }
    }

    private Node root;

    public void insert(Student student) {
        root = insertNode(root, student);
    }

    // Inserts at root using left/right rotations
    private Node insertNode(Node current, Student student) {
        if (current == null) {
            return new Node(student);
        }
        
        if (student.getSurname().compareTo(current.student.getSurname()) < 0) {
            current.left = insertNode(current.left, student);
            current = rotateRight(current);
        } else {
            current.right = insertNode(current.right, student);
            current = rotateLeft(current);
        }
        return current;
    }

    private Node rotateRight(Node current) {
        Node newRoot = current.left;
        current.left = newRoot.right;
        newRoot.right = current;
        return newRoot;
    }

    private Node rotateLeft(Node current) {
        Node newRoot = current.right;
        current.right = newRoot.left;
        newRoot.left = current;
        return newRoot;
    }

    public Student search(String surname) {
        Node resultNode = searchNode(root, surname);
        return resultNode != null ? resultNode.student : null;
    }

    private Node searchNode(Node current, String surname) {
        if (current == null) {
            return null;
        }
        
        int comparisonResult = current.student.getSurname().compareTo(surname);
        
        if (comparisonResult > 0) {
            return searchNode(current.left, surname);
        } else if (comparisonResult < 0) {
            return searchNode(current.right, surname);
        } else {
            return current;
        }
    }

    @Override
    public String toString() {
        if (root == null) {
            return "Tree is empty.";
        }

        StringBuilder builder = new StringBuilder();
        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        while (!queue.isEmpty()) {
            Node current = queue.poll();
            builder.append(current.student).append("\n");

            if (current.left != null) {
                queue.add(current.left);
            }
            if (current.right != null) {
                queue.add(current.right);
            }
        }
        return builder.toString();
    }
}
