package com.cybernetworkprotect.service;

import org.springframework.stereotype.Service;

import com.cybernetworkprotect.model.ScanResult;

import java.net.URI;
import java.net.URISyntaxException;
@Service
public class ScannerLien {




    public ScanResult scan(String link){
        if (link == null || link.isBlank()) {
            return new ScanResult("warning", "le champ n'as pas été rempli ou le lien est invalide");
        }

        URI uri;

        try {
            uri = new URI(link.trim());
        } catch (URISyntaxException e){
            return new ScanResult("danger", "Format de lien est invalide");
        }

        if (uri.getHost() == null) {
            return new ScanResult("danger", "Lien sans domaine valide");
        }

        

        if (!"https".equalsIgnoreCase(uri.getScheme())) {
            return new ScanResult("warning", "Lien non sécurisé EVITEZ D'Y ENTRER VOS INFORMATIONS PERSONNELLE");
        }

        /*String lower = link.toLowerCase().trim();*/

        String host = link.toLowerCase();
        
        String[] suspiciousDomains = {
            ".xyz", ".html", "reg?", "register",
            "exemple", "signup?", "free",
            "gift", "win", "promo", "exemple", "suspect",
            "ml", "g00gle", "faceb00k", "tw1tter", "instagr4m", "paypa1", "bank", "secure", "account", "update",
            "login", "verify", "confirm", "password", "support", "help", "service", "bonus",
            ".top"

        };
        for (String s : suspiciousDomains){
            if (host.contains(s)) {
                return new ScanResult("warning", "Lien ou raccourci suspect n'y effectuer AUCUNE TRANSACTIONS sous risque de perte");
            }
        }

        String[] raccourcies = {
            "bit.ly", "tinyurl", "t.co",
            "cutt.ly", "gratuit", "promo",
            ".buzz", ".top", ".ml", ".ga", ".cf"
        };
        for (String r : raccourcies){
            if (host.contains(r)) {
                return new ScanResult("warning", "Lien promotionnel suspect necessite surement le SPAM DANS DES DISSCUSSIONS OU DES GROUPES ET DES RISQUENT DE SIGNALEMENT entrennant la PERTE DE COMPTE");
            }
        }
        return new ScanResult("safe", "Lien SEMBLE SUR N'OUBLIEZ PAS DE CONSULTER NOS CONSEILS AVANT TOUTE OPERATIONS SUR LE NET POUR PLUS DE sécurité");
        
    }
    
        /*public ScanResult scan(String url) {
        if (url == null || url.isBlank()) {
            return new ScanResult("warning", " Aucun lien fourni");
        }
        url = url.toLowerCase().trim();
        // Vérification format lien
        boolean isLink =
                url.startsWith("http://")
             || url.startsWith("https://")
             || url.startsWith("www.");
        if (!isLink) {
            return new ScanResult(
                "danger",
                " Ce contenu n'est pas un lien valide"
            );
        }
        // Domaines très suspects (exemples MVP)
        String[] suspiciousDomains = {
            ".tk", ".ml", ".ga", ".cf",
            "bonus", "gratuit", "free",
            "gift", "win", "promo"
        };
        for (String d : suspiciousDomains) {
            if (url.contains(d)) {
                return new ScanResult(
                    "danger",
                    " Lien fortement suspect détecté"
                );
            }
        }
        // Liens raccourcis (dangereux par nature)
        String[] shorteners = {
            "bit.ly", "tinyurl", "t.co", "cutt.ly"
        };
        for (String s : shorteners) {
            if (url.contains(s)) {
                return new ScanResult(
                    "warning",
                    "Lien raccourci — destination inconnue"
                );
            }
        }
        // Par défaut : lien inconnu ≠ sûr
        return new ScanResult(
            "warning",
            " Lien inconnu, prudence recommandée"
        );
    }*/
}
