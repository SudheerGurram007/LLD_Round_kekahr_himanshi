package com.example.demo;

import java.util.*;
import java.util.concurrent.ConcurrentMap;

public class IncidentRepository implements IncidentRepo{
   private final Map<String, Incident> incidents = new ConcurrentMap<String, Incident>() {
       @Override
       public Incident putIfAbsent(String key, Incident value) {
           return null;
       }

       @Override
       public boolean remove(Object key, Object value) {
           return false;
       }

       @Override
       public boolean replace(String key, Incident oldValue, Incident newValue) {
           return false;
       }

       @Override
       public Incident replace(String key, Incident value) {
           return null;
       }

       @Override
       public int size() {
           return 0;
       }

       @Override
       public boolean isEmpty() {
           return false;
       }

       @Override
       public boolean containsKey(Object key) {
           return false;
       }

       @Override
       public boolean containsValue(Object value) {
           return false;
       }

       @Override
       public Incident get(Object key) {
           return null;
       }

       @Override
       public Incident put(String key, Incident value) {
           return null;
       }

       @Override
       public Incident remove(Object key) {
           return null;
       }

       @Override
       public void putAll(Map<? extends String, ? extends Incident> m) {

       }

       @Override
       public void clear() {

       }

       @Override
       public Set<String> keySet() {
           return Set.of();
       }

       @Override
       public Collection<Incident> values() {
           return List.of();
       }

       @Override
       public Set<Entry<String, Incident>> entrySet() {
           return Set.of();
       }

       public Incident save(Incident incident){
           incidents.put(incident.getId(), incident);
           return incident;
       }

       public Incident findById(String id){
           return incidents.get(id);
       }

       public List<Incident> findAll(IncidentStatus status){
           List<Incident> result = new ArrayList<Incident>();

           for( Incident incident : incidents.get()){
               if( status == null || incident.getStatus() == status){
                   result.add(incident);
               }
           }

           return result;
       }
   }
}
