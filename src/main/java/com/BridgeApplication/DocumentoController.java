package com.BridgeApplication;

import abstraction.Documento;
import concrete.*;
import implementation.GeradorArquivo;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/api/documentos")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class DocumentoController {

    @GetMapping("/gerar")
    public ResponseEntity<byte[]> gerarDocumento(
            @RequestParam String tipoDoc,
            @RequestParam String formato,
            @RequestParam(defaultValue = "Cliente Padrão") String nome) {

        // 1. Define o Gerador (Implementação)
        GeradorArquivo gerador;
        switch (formato.toLowerCase().trim()) {
            case "json": gerador = new GeradorJSON(); break;
            case "html": gerador = new GeradorHTML(); break;
            case "txt":  gerador = new GeradorTXT(); break;
            case "pdf":  gerador = new GeradorPDF(); break;
            default: return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        // 2. Define o Documento usando seus modelos específicos (Abstração)
        Documento documento;
        switch (tipoDoc.toLowerCase().trim()) {
            case "nota":
                documento = new NotaFiscal(gerador, nome, "Serviços de TI", 1500.0);
                break;
            case "relatorio":
                documento = new RelatorioGerencial(gerador, "Vendas: +20%", "Análise trimestral");
                break;
            case "proposta":
                documento = new PropostaComercial(gerador, nome, "Desenvolvimento Web", 5000.0);
                break;
            case "contrato":
                documento = new ContratoSimplificado(gerador, "Empresa X", nome, "Cláusulas padrão de sigilo.");
                break;
            default:
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        // 3. O Bridge processa e retorna a String formatada pelo Gerador
        String conteudoFinal = documento.gerar();

        // 4. Configura headers e envia os bytes para o React
        HttpHeaders headers = new HttpHeaders();
        headers.setContentDispositionFormData("attachment", tipoDoc + "." + formato);

        if (formato.equalsIgnoreCase("pdf")) {
            headers.setContentType(MediaType.TEXT_PLAIN);
        } else {
            headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        }

        return ResponseEntity.ok()
                .headers(headers)
                .body(conteudoFinal.getBytes(StandardCharsets.UTF_8));   }
}