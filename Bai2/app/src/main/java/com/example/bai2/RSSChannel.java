package com.example.bai2;

import org.simpleframework.xml.ElementList;
import org.simpleframework.xml.Root;

import java.util.List;

@Root(name = "channel", strict = false)
public class RSSChannel {

    @ElementList(inline = true, required = false)
    public List<RSSItem> item;
}
