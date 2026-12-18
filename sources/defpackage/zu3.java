package defpackage;

import org.telegram.tgnet.TLRPC;
public final class zu3 extends TLRPC.TL_document {
    public final TLRPC.ThemeSettings a;
    public final TLRPC.Document b;
    public final i6c c;
    public final h6c d;

    public zu3(TLRPC.ThemeSettings themeSettings) {
        this.a = themeSettings;
        i6c O0 = j6c.O0(j6c.o0(themeSettings));
        this.c = O0;
        O0.getClass();
        h6c h6cVar = new h6c();
        i6c.g(h6cVar, themeSettings);
        h6cVar.b = O0;
        this.d = h6cVar;
        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
        if (wallPaper instanceof TLRPC.TL_wallPaper) {
            TLRPC.Document document = ((TLRPC.TL_wallPaper) wallPaper).document;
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
