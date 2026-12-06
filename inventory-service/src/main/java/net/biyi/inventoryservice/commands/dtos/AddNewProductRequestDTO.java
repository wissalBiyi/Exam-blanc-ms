package net.biyi.inventoryservice.commands.dtos;

public record AddNewProductRequestDTO(String nom, Double prix, Integer quantite, EtatP etat,String categoryId) {
}