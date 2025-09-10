package in.sp.main.services;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.sp.main.entities.Resume;
import in.sp.main.entities.job;

@Service
public class Jobmatching {
	

    @Autowired
    private Jobservice jobservice;

    
   
    public String extractTextFromPDF(String filePath) {
        try (PDDocument document = PDDocument.load(new File(filePath))) {
            PDFTextStripper pdfStripper = new PDFTextStripper();
            String text = pdfStripper.getText(document);
            if (text == null || text.trim().isEmpty()) {
                System.out.println(" No text extracted from PDF: " + filePath);
                return "";
            }
            System.out.println(" Extracted text length: " + text.length());
            System.out.println("Preview: " + text.substring(0, Math.min(300, text.length())));
            return text.toLowerCase();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }
    public double calculateMatchPercentage(Resume resume, job job) {
        if (job.getRequiredSkills() == null || job.getRequiredSkills().isEmpty()) {
            return 0.0;
        }

        String resumeText = extractTextFromPDF(resume.getFilePath());
        if (resumeText.isEmpty()) return 0.0; 

        String[] jobSkills = job.getRequiredSkills().toLowerCase().split(",");
        int matched = 0;

        for (String skill : jobSkills) {
            String cleanSkill = skill.trim();
            if (!cleanSkill.isEmpty() && resumeText.contains(cleanSkill)) {
                matched++;
            }
        }

        return jobSkills.length == 0 ? 0 : (matched * 100.0 / jobSkills.length);
    }



    
    public List<Map<String, Object>> matchJobsWithResume(Resume resume) {
        List<job> allJobs = jobservice.alljobs();
        List<Map<String, Object>> matchedJobs = new ArrayList<>();

        for(int i=0; i<allJobs.size(); i++) {
            job j = allJobs.get(i);
            double percentage = calculateMatchPercentage(resume, j);

            Map<String, Object> jobMap = new HashMap<>();
            jobMap.put("job", j);
            jobMap.put("matchPercentage", percentage);

            matchedJobs.add(jobMap);
        }

       
        for(int i=0; i<matchedJobs.size(); i++) {
            for(int j=i+1; j<matchedJobs.size(); j++) {
                double p1 = (double) matchedJobs.get(i).get("matchPercentage");
                double p2 = (double) matchedJobs.get(j).get("matchPercentage");
                if(p2 > p1) {
                    Map<String, Object> temp = matchedJobs.get(i);
                    matchedJobs.set(i, matchedJobs.get(j));
                    matchedJobs.set(j, temp);
                }
            }
        }

        return matchedJobs;
    }

}
