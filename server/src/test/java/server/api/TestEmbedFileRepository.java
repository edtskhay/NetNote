package server.api;

import commons.EmbedFile;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;
import server.database.EmbedFileRepository;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public class TestEmbedFileRepository implements EmbedFileRepository {

    @Override
    public Optional<EmbedFile> getByNoteNoteTitleAndCollectionNameAndFileName(String noteTitle, String collectionName, String fileName) {
        return Optional.empty();
    }

    @Override
    public List<EmbedFile> getFilesByNoteNoteTitleAndCollectionName(String noteTitle, String collectionName) {
        return List.of();
    }

    @Override
    public void deleteAllByNoteNoteId(Long noteId) {

    }

    @Override
    public void flush() {

    }

    @Override
    public <S extends EmbedFile> S saveAndFlush(S entity) {
        return null;
    }

    @Override
    public <S extends EmbedFile> List<S> saveAllAndFlush(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public void deleteAllInBatch(Iterable<EmbedFile> entities) {

    }

    @Override
    public void deleteAllByIdInBatch(Iterable<Long> longs) {

    }

    @Override
    public void deleteAllInBatch() {

    }

    @Override
    public EmbedFile getOne(Long aLong) {
        return null;
    }

    @Override
    public EmbedFile getById(Long aLong) {
        return null;
    }

    @Override
    public EmbedFile getReferenceById(Long aLong) {
        return null;
    }

    @Override
    public <S extends EmbedFile> Optional<S> findOne(Example<S> example) {
        return Optional.empty();
    }

    @Override
    public <S extends EmbedFile> List<S> findAll(Example<S> example) {
        return List.of();
    }

    @Override
    public <S extends EmbedFile> List<S> findAll(Example<S> example, Sort sort) {
        return List.of();
    }

    @Override
    public <S extends EmbedFile> Page<S> findAll(Example<S> example, Pageable pageable) {
        return null;
    }

    @Override
    public <S extends EmbedFile> long count(Example<S> example) {
        return 0;
    }

    @Override
    public <S extends EmbedFile> boolean exists(Example<S> example) {
        return false;
    }

    @Override
    public <S extends EmbedFile, R> R findBy(Example<S> example, Function<FluentQuery.FetchableFluentQuery<S>, R> queryFunction) {
        return null;
    }

    @Override
    public <S extends EmbedFile> S save(S entity) {
        return null;
    }

    @Override
    public <S extends EmbedFile> List<S> saveAll(Iterable<S> entities) {
        return List.of();
    }

    @Override
    public Optional<EmbedFile> findById(Long aLong) {
        return Optional.empty();
    }

    @Override
    public boolean existsById(Long aLong) {
        return false;
    }

    @Override
    public List<EmbedFile> findAll() {
        return List.of();
    }

    @Override
    public List<EmbedFile> findAllById(Iterable<Long> longs) {
        return List.of();
    }

    @Override
    public long count() {
        return 0;
    }

    @Override
    public void deleteById(Long aLong) {

    }

    @Override
    public void delete(EmbedFile entity) {

    }

    @Override
    public void deleteAllById(Iterable<? extends Long> longs) {

    }

    @Override
    public void deleteAll(Iterable<? extends EmbedFile> entities) {

    }

    @Override
    public void deleteAll() {

    }

    @Override
    public List<EmbedFile> findAll(Sort sort) {
        return List.of();
    }

    @Override
    public Page<EmbedFile> findAll(Pageable pageable) {
        return null;
    }
}
