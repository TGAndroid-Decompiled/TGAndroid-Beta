package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class wcd extends ucd {
    public static final int constructor = 29770178;
    public int center_color;
    public int edge_color;
    public int end_date;
    public fwc gift;
    public int text_color;

    @Override
    public String getName() {
        return "webPageAttributeStarGiftAuction";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        jxc jxcVar;
        this.gift = fwc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.end_date = inputSerializedData.readInt32(z);
        fwc fwcVar = this.gift;
        if (fwcVar != null && (jxcVar = fwcVar.background) != null) {
            this.center_color = jxcVar.center_color;
            this.edge_color = jxcVar.edge_color;
            this.text_color = jxcVar.text_color;
        }
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(29770178);
        this.gift.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.end_date);
    }
}
