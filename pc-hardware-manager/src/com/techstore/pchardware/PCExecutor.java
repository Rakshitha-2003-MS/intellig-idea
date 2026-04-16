package com.techstore.pchardware;

import com.techstore.pchardware.hardware.Hardware;
import com.techstore.pchardware.pc.Pc;

public class PCExecutor {

    public static void main(String[] args) {

                // 1. Gaming PC - RTX 4090
                Pc gamingPc1 = new Pc();
                gamingPc1.pcId = 1;
                gamingPc1.brand = "Alienware";
                gamingPc1.processor = "Intel i9-13900K";
                Hardware gamingGpu1 = new Hardware();
                gamingGpu1.component = "Graphics Card";
                gamingGpu1.manufacturer = "NVIDIA";
                gamingGpu1.capacity = 24;
                gamingGpu1.type = "RTX 4090";
                gamingGpu1.price = 2500.00;
                gamingPc1.hardware = gamingGpu1;

                // 2. Workstation - RTX A6000
                Pc workstationPc1 = new Pc();
                workstationPc1.pcId = 2;
                workstationPc1.brand = "Dell Precision";
                workstationPc1.processor = "AMD Ryzen 9 7950X";
                Hardware workstationGpu1 = new Hardware();
                workstationGpu1.component = "GPU";
                workstationGpu1.manufacturer = "NVIDIA";
                workstationGpu1.capacity = 48;
                workstationGpu1.type = "RTX A6000";
                workstationGpu1.price = 4500.00;
                workstationPc1.hardware = workstationGpu1;

                // 3. Gaming PC - RX 7900 XTX
                Pc gamingPc2 = new Pc();
                gamingPc2.pcId = 3;
                gamingPc2.brand = "ASUS ROG";
                gamingPc2.processor = "Intel i7-13700K";
                Hardware gamingGpu2 = new Hardware();
                gamingGpu2.component = "Graphics Card";
                gamingGpu2.manufacturer = "AMD";
                gamingGpu2.capacity = 24;
                gamingGpu2.type = "RX 7900 XTX";
                gamingGpu2.price = 1200.00;
                gamingPc2.hardware = gamingGpu2;

                // 4. Creator PC - RTX 4080
                Pc creatorPc1 = new Pc();
                creatorPc1.pcId = 4;
                creatorPc1.brand = "HP Omen";
                creatorPc1.processor = "Intel i9-14900K";
                Hardware creatorGpu1 = new Hardware();
                creatorGpu1.component = "GPU";
                creatorGpu1.manufacturer = "NVIDIA";
                creatorGpu1.capacity = 16;
                creatorGpu1.type = "RTX 4080";
                creatorGpu1.price = 1400.00;
                creatorPc1.hardware = creatorGpu1;

                // 5. Budget Gaming - RTX 4060
                Pc budgetGamingPc1 = new Pc();
                budgetGamingPc1.pcId = 5;
                budgetGamingPc1.brand = "Lenovo Legion";
                budgetGamingPc1.processor = "AMD Ryzen 5 7600X";
                Hardware budgetGpu1 = new Hardware();
                budgetGpu1.component = "Graphics Card";
                budgetGpu1.manufacturer = "NVIDIA";
                budgetGpu1.capacity = 8;
                budgetGpu1.type = "RTX 4060";
                budgetGpu1.price = 350.00;
                budgetGamingPc1.hardware = budgetGpu1;

                // 6. Office PC - SSD
                Pc officePc1 = new Pc();
                officePc1.pcId = 6;
                officePc1.brand = "Dell Optiplex";
                officePc1.processor = "Intel i5-13400";
                Hardware officeSsd1 = new Hardware();
                officeSsd1.component = "SSD";
                officeSsd1.manufacturer = "Samsung";
                officeSsd1.capacity = 1000;
                officeSsd1.type = "NVMe Gen4";
                officeSsd1.price = 120.00;
                officePc1.hardware = officeSsd1;

                // 7. Content Creation - RAM
                Pc contentPc1 = new Pc();
                contentPc1.pcId = 7;
                contentPc1.brand = "Corsair Vengeance";
                contentPc1.processor = "AMD Ryzen 7 7700X";
                Hardware contentRam1 = new Hardware();
                contentRam1.component = "RAM";
                contentRam1.manufacturer = "Corsair";
                contentRam1.capacity = 64;
                contentRam1.type = "DDR5-6000";
                contentRam1.price = 350.00;
                contentPc1.hardware = contentRam1;

                // 8. High-End Gaming - CPU Cooler
                Pc highEndPc1 = new Pc();
                highEndPc1.pcId = 8;
                highEndPc1.brand = "Custom Build";
                highEndPc1.processor = "Intel i9-14900KS";
                Hardware highEndCooler1 = new Hardware();
                highEndCooler1.component = "CPU Cooler";
                highEndCooler1.manufacturer = "NZXT";
                highEndCooler1.capacity = 360;
                highEndCooler1.type = "AIO Liquid";
                highEndCooler1.price = 250.00;
                highEndPc1.hardware = highEndCooler1;

                // 9. Server PC - HDD
                Pc serverPc1 = new Pc();
                serverPc1.pcId = 9;
                serverPc1.brand = "HP ProLiant";
                serverPc1.processor = "Intel Xeon Gold";
                Hardware serverHdd1 = new Hardware();
                serverHdd1.component = "HDD";
                serverHdd1.manufacturer = "Seagate";
                serverHdd1.capacity = 18000;
                serverHdd1.type = "Enterprise";
                serverHdd1.price = 450.00;
                serverPc1.hardware = serverHdd1;

                // 10. Gaming Laptop Equivalent - RTX 4070
                Pc laptopGamingPc1 = new Pc();
                laptopGamingPc1.pcId = 10;
                laptopGamingPc1.brand = "MSI";
                laptopGamingPc1.processor = "Intel i7-13700H";
                Hardware laptopGpu1 = new Hardware();
                laptopGpu1.component = "GPU";
                laptopGpu1.manufacturer = "NVIDIA";
                laptopGpu1.capacity = 8;
                laptopGpu1.type = "RTX 4070 Laptop";
                laptopGpu1.price = 800.00;
                laptopGamingPc1.hardware = laptopGpu1;

                // 11. Mid-Range Gaming - RX 6700 XT
                Pc midRangePc1 = new Pc();
                midRangePc1.pcId = 11;
                midRangePc1.brand = "Gigabyte";
                midRangePc1.processor = "AMD Ryzen 5 5600X";
                Hardware midRangeGpu1 = new Hardware();
                midRangeGpu1.component = "Graphics Card";
                midRangeGpu1.manufacturer = "AMD";
                midRangeGpu1.capacity = 12;
                midRangeGpu1.type = "RX 6700 XT";
                midRangeGpu1.price = 450.00;
                midRangePc1.hardware = midRangeGpu1;

                // 12. Photo Editing - M.2 SSD
                Pc photoPc1 = new Pc();
                photoPc1.pcId = 12;
                photoPc1.brand = "Apple iMac";
                photoPc1.processor = "Apple M3 Max";
                Hardware photoSsd1 = new Hardware();
                photoSsd1.component = "SSD";
                photoSsd1.manufacturer = "Samsung";
                photoSsd1.capacity = 2000;
                photoSsd1.type = "M.2 NVMe";
                photoSsd1.price = 250.00;
                photoPc1.hardware = photoSsd1;

                // 13. Streaming PC - Capture Card
                Pc streamingPc1 = new Pc();
                streamingPc1.pcId = 13;
                streamingPc1.brand = "Custom Stream";
                streamingPc1.processor = "AMD Ryzen 7 5800X";
                Hardware captureCard1 = new Hardware();
                captureCard1.component = "Capture Card";
                captureCard1.manufacturer = "Elgato";
                captureCard1.capacity = 4;
                captureCard1.type = "4K60 HDR";
                captureCard1.price = 220.00;
                streamingPc1.hardware = captureCard1;

                // 14. Budget Office - DDR4 RAM
                Pc budgetOfficePc1 = new Pc();
                budgetOfficePc1.pcId = 14;
                budgetOfficePc1.brand = "Acer Aspire";
                budgetOfficePc1.processor = "Intel i3-12100";
                Hardware budgetRam1 = new Hardware();
                budgetRam1.component = "RAM";
                budgetRam1.manufacturer = "Kingston";
                budgetRam1.capacity = 16;
                budgetRam1.type = "DDR4-3200";
                budgetRam1.price = 60.00;
                budgetOfficePc1.hardware = budgetRam1;

                // 15. AI/ML Workstation - RTX A5000
                Pc aiPc1 = new Pc();
                aiPc1.pcId = 15;
                aiPc1.brand = "NVIDIA DGX";
                aiPc1.processor = "AMD Threadripper";
                Hardware aiGpu1 = new Hardware();
                aiGpu1.component = "GPU";
                aiGpu1.manufacturer = "NVIDIA";
                aiGpu1.capacity = 24;
                aiGpu1.type = "RTX A5000";
                aiGpu1.price = 2800.00;
                aiPc1.hardware = aiGpu1;

                // 16. Video Editing - Threadripper
                Pc videoPc1 = new Pc();
                videoPc1.pcId = 16;
                videoPc1.brand = "Custom Workstation";
                videoPc1.processor = "AMD Threadripper 5965WX";
                Hardware videoRam1 = new Hardware();
                videoRam1.component = "RAM";
                videoRam1.manufacturer = "G.Skill";
                videoRam1.capacity = 128;
                videoRam1.type = "DDR4-3600";
                videoRam1.price = 800.00;
                videoPc1.hardware = videoRam1;

                // 17. Compact PC - Mini SSD
                Pc compactPc1 = new Pc();
                compactPc1.pcId = 17;
                compactPc1.brand = "Intel NUC";
                compactPc1.processor = "Intel i7-1260P";
                Hardware compactSsd1 = new Hardware();
                compactSsd1.component = "SSD";
                compactSsd1.manufacturer = "WD";
                compactSsd1.capacity = 512;
                compactSsd1.type = "M.2 NVMe";
                compactSsd1.price = 80.00;
                compactPc1.hardware = compactSsd1;

                // 18. Enterprise Server - Xeon CPU
                Pc enterprisePc1 = new Pc();
                enterprisePc1.pcId = 18;
                enterprisePc1.brand = "Dell PowerEdge";
                enterprisePc1.processor = "Intel Xeon Platinum";
                Hardware enterpriseCpu1 = new Hardware();
                enterpriseCpu1.component = "CPU";
                enterpriseCpu1.manufacturer = "Intel";
                enterpriseCpu1.capacity = 56;
                enterpriseCpu1.type = "Xeon Platinum 8380";
                enterpriseCpu1.price = 8500.00;
                enterprisePc1.hardware = enterpriseCpu1;

                // 19. Entry-Level Gaming - GTX 1660
                Pc entryGamingPc1 = new Pc();
                entryGamingPc1.pcId = 19;
                entryGamingPc1.brand = "HP Pavilion";
                entryGamingPc1.processor = "AMD Ryzen 3 5300G";
                Hardware entryGpu1 = new Hardware();
                entryGpu1.component = "Graphics Card";
                entryGpu1.manufacturer = "NVIDIA";
                entryGpu1.capacity = 6;
                entryGpu1.type = "GTX 1660 Super";
                entryGpu1.price = 250.00;
                entryGamingPc1.hardware = entryGpu1;

                // 20. Professional Workstation - Quadro RTX 6000
                Pc proWorkstationPc1 = new Pc();
                proWorkstationPc1.pcId = 20;
                proWorkstationPc1.brand = "Lenovo ThinkStation";
                proWorkstationPc1.processor = "Intel Xeon W-3400";
                Hardware proGpu1 = new Hardware();
                proGpu1.component = "GPU";
                proGpu1.manufacturer = "NVIDIA";
                proGpu1.capacity = 48;
                proGpu1.type = "Quadro RTX 6000";
                proGpu1.price = 6500.00;
                proWorkstationPc1.hardware = proGpu1;

                // Execute all 20 PCs
                gamingPc1.getPcDetails();
                workstationPc1.getPcDetails();
                gamingPc2.getPcDetails();
                creatorPc1.getPcDetails();
                budgetGamingPc1.getPcDetails();
                officePc1.getPcDetails();
                contentPc1.getPcDetails();
                highEndPc1.getPcDetails();
                serverPc1.getPcDetails();
                laptopGamingPc1.getPcDetails();
                midRangePc1.getPcDetails();
                photoPc1.getPcDetails();
                streamingPc1.getPcDetails();
                budgetOfficePc1.getPcDetails();
                aiPc1.getPcDetails();
                videoPc1.getPcDetails();
                compactPc1.getPcDetails();
                enterprisePc1.getPcDetails();
                entryGamingPc1.getPcDetails();
                proWorkstationPc1.getPcDetails();
    }
}
