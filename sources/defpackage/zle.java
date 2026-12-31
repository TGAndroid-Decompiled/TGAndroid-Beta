package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class zle extends TLMethod {
    public h4c peer;
    public ArrayList<Integer> stories;
    public String title;

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return c0d.a(inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "stories.createAlbum";
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1553754395);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.title);
        Vector.serializeInt(outputSerializedData, this.stories);
    }
}
