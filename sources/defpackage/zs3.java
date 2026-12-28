package defpackage;

import org.telegram.tgnet.TLRPC;
public final class zs3 extends TLRPC.TL_document {
    public final hsc a;
    public final TLRPC.Document b;
    public final zie c;
    public final yie d;

    public zs3(hsc hscVar) {
        this.a = hscVar;
        zie Q0 = aje.Q0(aje.p0(hscVar));
        this.c = Q0;
        Q0.getClass();
        yie yieVar = new yie();
        zie.g(yieVar, hscVar);
        yieVar.b = Q0;
        this.d = yieVar;
        s1d s1dVar = hscVar.wallpaper;
        if (s1dVar instanceof w1d) {
            TLRPC.Document document = ((w1d) s1dVar).document;
            this.b = document;
            this.id = document.id;
            this.access_hash = document.access_hash;
            this.file_reference = document.file_reference;
            this.user_id = document.user_id;
            this.date = document.date;
            this.file_name = document.file_name;
            this.mime_type = document.mime_type;
            this.size = document.size;
            this.thumbs = document.thumbs;
            this.version = document.version;
            this.dc_id = document.dc_id;
            this.key = document.key;
            this.iv = document.iv;
            this.attributes = document.attributes;
            return;
        }
        this.id = -2147483648L;
        this.dc_id = Integer.MIN_VALUE;
    }
}
