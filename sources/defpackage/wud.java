package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
public final class wud extends TLObject {
    public String address;
    public ArrayList<vud> attributes = new ArrayList<>();
    public String collection_address;
    public ocd content_url;
    public String description;
    public nub extra;
    private int flags;
    public fwc gift;
    public ocd image;
    public ocd image_small;
    public String index;
    public ocd lottie;
    public String name;
    public String owner_address;

    public static wud a(InputSerializedData inputSerializedData, int i, boolean z) {
        wud wudVar;
        if (389937907 != i) {
            wudVar = null;
        } else {
            wudVar = new wud();
        }
        return (wud) TLObject.TLdeserialize("wallet.nftItem", wudVar, inputSerializedData, i, z);
    }

    @Override
    public final String getName() {
        return "wallet.nftItem";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.collection_address = inputSerializedData.readString(z);
        }
        this.address = inputSerializedData.readString(z);
        this.owner_address = inputSerializedData.readString(z);
        this.index = inputSerializedData.readString(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.name = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.description = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.image = ocd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.image_small = ocd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.content_url = ocd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.lottie = ocd.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            this.attributes = Vector.deserialize(inputSerializedData, new ctd((byte) 8), z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.extra = nub.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.gift = fwc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        outputSerializedData.writeInt32(389937907);
        int i = this.flags;
        boolean z10 = false;
        if (this.collection_address != null) {
            z = true;
        } else {
            z = false;
        }
        int flag = TLObject.setFlag(i, 1, z);
        this.flags = flag;
        if (this.name != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        int flag2 = TLObject.setFlag(flag, 2, z2);
        this.flags = flag2;
        if (this.description != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        int flag3 = TLObject.setFlag(flag2, 4, z3);
        this.flags = flag3;
        if (this.image != null) {
            z4 = true;
        } else {
            z4 = false;
        }
        int flag4 = TLObject.setFlag(flag3, 8, z4);
        this.flags = flag4;
        if (this.image_small != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        int flag5 = TLObject.setFlag(flag4, 16, z5);
        this.flags = flag5;
        if (this.content_url != null) {
            z6 = true;
        } else {
            z6 = false;
        }
        int flag6 = TLObject.setFlag(flag5, 32, z6);
        this.flags = flag6;
        if (this.lottie != null) {
            z7 = true;
        } else {
            z7 = false;
        }
        int flag7 = TLObject.setFlag(flag6, 64, z7);
        this.flags = flag7;
        ArrayList<vud> arrayList = this.attributes;
        if (arrayList != null && !arrayList.isEmpty()) {
            z8 = true;
        } else {
            z8 = false;
        }
        int flag8 = TLObject.setFlag(flag7, 128, z8);
        this.flags = flag8;
        if (this.extra != null) {
            z9 = true;
        } else {
            z9 = false;
        }
        int flag9 = TLObject.setFlag(flag8, 256, z9);
        this.flags = flag9;
        if (this.gift != null) {
            z10 = true;
        }
        int flag10 = TLObject.setFlag(flag9, 512, z10);
        this.flags = flag10;
        outputSerializedData.writeInt32(flag10);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.collection_address);
        }
        outputSerializedData.writeString(this.address);
        outputSerializedData.writeString(this.owner_address);
        outputSerializedData.writeString(this.index);
        if (TLObject.hasFlag(this.flags, 2)) {
            outputSerializedData.writeString(this.name);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeString(this.description);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.image.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.image_small.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.content_url.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 64)) {
            this.lottie.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 128)) {
            Vector.serialize(outputSerializedData, this.attributes);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.extra.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.gift.serializeToStream(outputSerializedData);
        }
    }
}
