package com.cybernetworkprotect.controller;
import org.springframework.web.bind.annotation.RestController;
import com.cybernetworkprotect.model.ScanResult;
import com.cybernetworkprotect.model.ScanRequest;
import com.cybernetworkprotect.service.ScannerLien;
import com.cybernetworkprotect.service.ScannerMessage;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@RestController
@RequestMapping("/scan")
public class MainController {

    private static final Logger logger = LoggerFactory.getLogger(MainController.class);
    private final ScannerLien scannerLien;
    private final ScannerMessage scannermessage;

    public MainController(ScannerLien scannerLien, ScannerMessage scannermessage){
        this.scannerLien = scannerLien;
        this.scannermessage = scannermessage;
    }



    
    @PostMapping("/link")
    public ScanResult scanLink(@RequestBody ScanRequest request) {
        
        String link = request.getText();
        /*logger pour chaque analyse de lien */
        logger.info("Analyse du lien reçu : {}", link);
        ScanResult result = scannerLien.scan(link);

        logger.info("Resultat de l'analyse du lien : level = {}, message = {}", result.getLevel(), result.getMessage());
        return result;

    }

    @PostMapping("/message")
    public ScanResult scanMessage(@RequestBody ScanRequest request) {

        String message = request.getText();
        /*logger pour chaque analyse de message */
        logger.info("Analyse du message reçu : {}", message);
        ScanResult result = scannermessage.analyze(message);

        logger.info("Resultat de l'analyse du message : level = {}, message = {}", result.getLevel(), result.getMessage());
        return result;
    }
    
        /*@PostMapping("/analyze")
    @ResponseBody
    public ScanResult analyze(@RequestBody ScanRequest request) {
        String text = request.getText();

        return scannermessage.analyze(text);
    }
    @PostMapping("/scan")
    @ResponseBody
    public ScanResult scan(@RequestBody ScanRequest request) {
        String link = request.getText();

        return scannerLien.scan(link);
    }*/
}

