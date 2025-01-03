package server.service;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;
import java.util.stream.Stream;

public interface StorageService {

    void init();

    void store(Path destination, MultipartFile file);

    Stream<Path> loadAll();

    Path load(Path path);

    Resource loadAsResource(Path path);

    void deleteAll();

}
