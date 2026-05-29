package br.com.fiap.monitoramento.service;

import br.com.fiap.monitoramento.model.entity.*;
import br.com.fiap.monitoramento.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class LeituraDadosService implements CommandLineRunner {

    private final MonitoramentoRepository mRepo;
    private final SafraRepository sRepo;

    public LeituraDadosService(MonitoramentoRepository mRepo, SafraRepository sRepo) {
        this.mRepo = mRepo;
        this.sRepo = sRepo;
    }

    @Override
    public void run(String... args) throws Exception {

        // Leitura do Solo (timun_akhir.csv)
        try (var br = new BufferedReader(new InputStreamReader(getClass().getResourceAsStream("/data/timun_akhir.csv")))) {
            br.readLine();
            String line;
            while ((line = br.readLine()) != null) {
                String[] c = line.split(",");
                if (c.length < 2) continue;
                MonitoramentoEntity m = new MonitoramentoEntity();
                m.setTimestamp(LocalDateTime.parse(c[0], DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
                m.setMoisture(Double.parseDouble(c[1]));
                mRepo.save(m);
            }
        }

        // Leitura do Histórico da Safra (yield_df.csv)
        try (var br = new BufferedReader(new InputStreamReader(getClass().getResourceAsStream("/data/yield_df.csv")))) {
            br.readLine();
            String line;
            while ((line = br.readLine()) != null) {
                String[] c = line.split(",");
                if (c.length < 8) continue;

                try {
                    SafraEntity s = new SafraEntity();
                    s.setArea(c[1]);
                    s.setItem(c[2]);
                    s.setAno(Integer.parseInt(c[3]));
                    s.setYield(Double.parseDouble(c[4]));
                    s.setPesticides(Double.parseDouble(c[5]));
                    s.setAvgTemp(Double.parseDouble(c[7]));
                    sRepo.save(s);
                } catch (NumberFormatException e) {
                    // Ignora linhas com formatação numérica errada
                }
            }
        }
        System.out.println("Processamento dos datasets finalizado!");
    }
}