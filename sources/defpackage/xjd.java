package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class xjd extends TLObject {
    public ytc actions_graph;
    public ytc growth_graph;
    public ytc languages_graph;
    public wtc members;
    public ytc members_graph;
    public wtc messages;
    public ytc messages_graph;
    public ytc new_members_by_source_graph;
    public xtc period;
    public wtc posters;
    public ArrayList<cuc> top_admins;
    public ytc top_hours_graph;
    public ArrayList<duc> top_inviters;
    public ArrayList<euc> top_posters;
    public ArrayList<k2d> users;
    public wtc viewers;
    public ytc weekdays_graph;

    @Override
    public final String getName() {
        return "stats.megagroupStats";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        int readInt32 = inputSerializedData.readInt32(z);
        if (-1237848657 != readInt32) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        this.period = (xtc) TLObject.TLdeserialize("statsDateRangeDays", tLObject, inputSerializedData, readInt32, z);
        this.members = wtc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.messages = wtc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.viewers = wtc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.posters = wtc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.growth_graph = ytc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.members_graph = ytc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_members_by_source_graph = ytc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.languages_graph = ytc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.messages_graph = ytc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.actions_graph = ytc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.top_hours_graph = ytc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.weekdays_graph = ytc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.top_posters = Vector.deserialize(inputSerializedData, new bgd((byte) 27), z);
        this.top_admins = Vector.deserialize(inputSerializedData, new bgd((byte) 28), z);
        this.top_inviters = Vector.deserialize(inputSerializedData, new bgd((byte) 29), z);
        this.users = Vector.deserialize(inputSerializedData, new nfe((byte) 5), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-276825834);
        this.period.serializeToStream(outputSerializedData);
        this.members.serializeToStream(outputSerializedData);
        this.messages.serializeToStream(outputSerializedData);
        this.viewers.serializeToStream(outputSerializedData);
        this.posters.serializeToStream(outputSerializedData);
        this.growth_graph.serializeToStream(outputSerializedData);
        this.members_graph.serializeToStream(outputSerializedData);
        this.new_members_by_source_graph.serializeToStream(outputSerializedData);
        this.languages_graph.serializeToStream(outputSerializedData);
        this.messages_graph.serializeToStream(outputSerializedData);
        this.actions_graph.serializeToStream(outputSerializedData);
        this.top_hours_graph.serializeToStream(outputSerializedData);
        this.weekdays_graph.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.top_posters);
        Vector.serialize(outputSerializedData, this.top_admins);
        Vector.serialize(outputSerializedData, this.top_inviters);
        Vector.serialize(outputSerializedData, this.users);
    }
}
