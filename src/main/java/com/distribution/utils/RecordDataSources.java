package com.distribution.utils;

import net.sf.jasperreports.engine.data.JRMapCollectionDataSource;

import java.lang.reflect.RecordComponent;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Jasper data source for Java records.
 *
 * <p>
 * Jasper's {@code JRBeanCollectionDataSource} reads fields the JavaBeans way
 * ({@code getCnp()}), but records expose accessors named after their components
 * ({@code cnp()}). This turns each record into a map of component name to
 * value, which {@link JRMapCollectionDataSource} reads by field name.
 */
public final class RecordDataSources {
    private RecordDataSources() {
    }

    public static JRMapCollectionDataSource from(Collection<? extends Record> records) {
        List<Map<String, ?>> rows = records.stream().<Map<String, ?>>map(RecordDataSources::toMap).toList();
        return new JRMapCollectionDataSource(rows);
    }

    static Map<String, Object> toMap(Record record) {
        Map<String, Object> row = new LinkedHashMap<>();
        for (RecordComponent component : record.getClass().getRecordComponents()) {
            try {
                row.put(component.getName(), component.getAccessor().invoke(record));
            } catch (ReflectiveOperationException e) {
                throw new IllegalStateException(
                        "Cannot read " + component.getName() + " from " + record.getClass().getSimpleName(), e);
            }
        }
        return row;
    }
}
