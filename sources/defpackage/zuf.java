package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLObject;
public final class zuf extends TLObject {
    public static final int i = 0;
    public String a;
    public r9c b;
    public ArrayList c;
    public int d;
    public String e;
    public boolean f;

    public static zuf a(double d, double d2, long j, int i2, int i3, int i4, int i5) {
        ?? tLObject = new TLObject();
        ?? tLObject2 = new TLObject();
        tLObject.b = tLObject2;
        g4c g4cVar = new g4c((byte) 0);
        tLObject2.geo_point = g4cVar;
        tLObject2.access_hash = j;
        g4cVar.lat = d;
        g4cVar._long = d2;
        tLObject2.w = i2;
        tLObject2.h = i3;
        tLObject2.zoom = i4;
        tLObject2.scale = i5;
        tLObject.e = "image/png";
        tLObject.a = String.format(Locale.US, "maps_%.6f_%.6f_%d_%d_%d_%d.png", Double.valueOf(d), Double.valueOf(d2), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
        tLObject.c = new ArrayList();
        return tLObject;
    }

    public static zuf b(t0c t0cVar, int i2, int i3, int i4, int i5) {
        return a(t0cVar.lat, t0cVar._long, t0cVar.access_hash, i2, i3, i4, i5);
    }

    public static zuf c(f2d f2dVar) {
        if (f2dVar instanceof g2d) {
            ?? tLObject = new TLObject();
            g2d g2dVar = (g2d) f2dVar;
            ?? tLObject2 = new TLObject();
            tLObject.b = tLObject2;
            String str = f2dVar.url;
            tLObject.a = str;
            tLObject2.url = str;
            tLObject2.access_hash = g2dVar.access_hash;
            tLObject.d = g2dVar.size;
            tLObject.e = g2dVar.mime_type;
            tLObject.c = g2dVar.attributes;
            return tLObject;
        } else if (f2dVar instanceof h2d) {
            ?? tLObject3 = new TLObject();
            h2d h2dVar = (h2d) f2dVar;
            ?? tLObject4 = new TLObject();
            tLObject3.b = tLObject4;
            String str2 = f2dVar.url;
            tLObject3.a = str2;
            tLObject4.url = str2;
            tLObject4.access_hash = h2dVar.access_hash;
            tLObject3.d = h2dVar.size;
            tLObject3.e = h2dVar.mime_type;
            tLObject3.c = h2dVar.attributes;
            tLObject3.f = true;
            return tLObject3;
        } else {
            return null;
        }
    }
}
