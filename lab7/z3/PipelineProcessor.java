public class PipelineProcessor {
    
    public void executeBrokenPipeline() {
        try (TrackedResource reader = new TrackedResource("источник данных");
             TrackedResource writer = new TrackedResource("файл назначения")) {

            reader.read();
            writer.write();
            
            throw new IllegalStateException("внезапный сбой сети или диска");

        }
    }
}
