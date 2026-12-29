package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class wjd extends TLObject {
    public fuc enabled_notifications;
    public wtc followers;
    public ytc followers_graph;
    public ytc growth_graph;
    public ytc interactions_graph;
    public ytc iv_interactions_graph;
    public ytc languages_graph;
    public ytc mute_graph;
    public ytc new_followers_by_source_graph;
    public xtc period;
    public ytc reactions_by_emotion_graph;
    public wtc reactions_per_post;
    public wtc reactions_per_story;
    public ArrayList<rmc> recent_posts_interactions;
    public wtc shares_per_post;
    public wtc shares_per_story;
    public ytc story_interactions_graph;
    public ytc story_reactions_by_emotion_graph;
    public ytc top_hours_graph;
    public ytc views_by_source_graph;
    public wtc views_per_post;
    public wtc views_per_story;

    @Override
    public final String getName() {
        return "stats.broadcastStats";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        int readInt32 = inputSerializedData.readInt32(z);
        TLObject tLObject2 = null;
        if (-1237848657 != readInt32) {
            tLObject = null;
        } else {
            tLObject = new TLObject();
        }
        this.period = (xtc) TLObject.TLdeserialize("statsDateRangeDays", tLObject, inputSerializedData, readInt32, z);
        this.followers = wtc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.views_per_post = wtc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.shares_per_post = wtc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.reactions_per_post = wtc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.views_per_story = wtc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.shares_per_story = wtc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.reactions_per_story = wtc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        int readInt322 = inputSerializedData.readInt32(z);
        if (-875679776 == readInt322) {
            tLObject2 = new TLObject();
        }
        this.enabled_notifications = (fuc) TLObject.TLdeserialize("statsPercentValue", tLObject2, inputSerializedData, readInt322, z);
        this.growth_graph = ytc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.followers_graph = ytc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.mute_graph = ytc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.top_hours_graph = ytc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.interactions_graph = ytc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.iv_interactions_graph = ytc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.views_by_source_graph = ytc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_followers_by_source_graph = ytc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.languages_graph = ytc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.reactions_by_emotion_graph = ytc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.story_interactions_graph = ytc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.story_reactions_by_emotion_graph = ytc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.recent_posts_interactions = Vector.deserialize(inputSerializedData, new bgd((byte) 26), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(963421692);
        this.period.serializeToStream(outputSerializedData);
        this.followers.serializeToStream(outputSerializedData);
        this.views_per_post.serializeToStream(outputSerializedData);
        this.shares_per_post.serializeToStream(outputSerializedData);
        this.reactions_per_post.serializeToStream(outputSerializedData);
        this.views_per_story.serializeToStream(outputSerializedData);
        this.shares_per_story.serializeToStream(outputSerializedData);
        this.reactions_per_story.serializeToStream(outputSerializedData);
        this.enabled_notifications.serializeToStream(outputSerializedData);
        this.growth_graph.serializeToStream(outputSerializedData);
        this.followers_graph.serializeToStream(outputSerializedData);
        this.mute_graph.serializeToStream(outputSerializedData);
        this.top_hours_graph.serializeToStream(outputSerializedData);
        this.interactions_graph.serializeToStream(outputSerializedData);
        this.iv_interactions_graph.serializeToStream(outputSerializedData);
        this.views_by_source_graph.serializeToStream(outputSerializedData);
        this.new_followers_by_source_graph.serializeToStream(outputSerializedData);
        this.languages_graph.serializeToStream(outputSerializedData);
        this.reactions_by_emotion_graph.serializeToStream(outputSerializedData);
        this.story_interactions_graph.serializeToStream(outputSerializedData);
        this.story_reactions_by_emotion_graph.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.recent_posts_interactions);
    }
}
