package br.edu.utfpr.td.tsi.a3aw.endpoint;

import java.util.List;
import jakarta.xml.bind.annotation.XmlAnyElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "collection")
public class GenericListWrapper<T> {

    private List<T> items;

    public GenericListWrapper() {
    }

    public GenericListWrapper(List<T> items) {
        this.items = items;
    }

    @XmlAnyElement(lax = true)
    public List<T> getItems() {
        return items;
    }
}