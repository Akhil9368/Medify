//package Avyaktbackend.Dao;
//
//import java.util.List;
//
//import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
//
//import Avyaktbackend.entity.AudioDocument;
//
//public interface AudioSearchRepository 
//extends ElasticsearchRepository<AudioDocument, Long> {
//
//List<AudioDocument> findByTitleContainingOrKeywordsContaining(
//    String title, String keywords);
//}
