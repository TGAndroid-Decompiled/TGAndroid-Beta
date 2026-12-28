package defpackage;

import org.telegram.tgnet.TLRPC;
public final class xdb {
    public int a;
    public String b;
    public TLRPC.Photo c;
    public TLRPC.Document d;

    public static xdb a(xrc xrcVar) {
        ?? obj = new Object();
        obj.a = xrcVar.album_id;
        obj.b = xrcVar.title;
        obj.c = xrcVar.icon_photo;
        obj.d = xrcVar.icon_video;
        return obj;
    }
}
