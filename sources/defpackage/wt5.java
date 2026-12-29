package defpackage;

import org.telegram.tgnet.TLRPC;
public final class wt5 extends TLRPC.PhotoSize {
    public final TLRPC.Photo a;
    public final w8c b;

    public wt5(TLRPC.Photo photo) {
        this.a = photo;
        w8c w8cVar = new w8c((byte) 0);
        w8cVar.id = photo.id;
        w8cVar.file_reference = photo.file_reference;
        w8cVar.access_hash = photo.access_hash;
        this.b = w8cVar;
    }
}
