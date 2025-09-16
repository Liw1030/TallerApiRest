//package com.sistemaBlog.sistemaBlog.repository;
//
//import com.sistemaBlog.sistemaBlog.model.Posteo;
//import org.springframework.stereotype.Repository;
//
//
//import java.util.ArrayList;
//import java.util.List;
//
//@Repository
//public class PosteoRepository implements IposteoRepository{
//
//    private  List<Posteo> posteo = new ArrayList<>();
//
//    public PosteoRepository(){
//        posteo.add(new Posteo(1L, "Primer post", "Johana Usaquen"));
//        posteo.add(new Posteo(2L, "Segundo post", "Profe Ana"));
//    }
//
//    @Override
//    public List<Posteo> findAll() {
//        return posteo;
//    }
//
//    @Override
//    public Posteo findById(Long id) {
//        for (Posteo p: posteo){
//            if (p.getId().equals(id)){
//                return p;
//            }
//        }
//        return null;
//    }
//
//    @Override
//    public void save(Posteo posteo) {
//        this.posteo.add(posteo);
//    }
//}
