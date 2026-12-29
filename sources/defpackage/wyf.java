package defpackage;

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLObject;
public final class wyf extends TLObject {
    public static final int i = 0;
    public String a;
    public icc b;
    public ArrayList c;
    public int d;
    public String e;
    public boolean f;

    public static wyf a(double d, double d2, long j, int i2, int i3, int i4, int i5) {
        ?? tLObject = new TLObject();
        ?? tLObject2 = new TLObject();
        tLObject.b = tLObject2;
        x6c x6cVar = new x6c((byte) 0);
        tLObject2.geo_point = x6cVar;
        tLObject2.access_hash = j;
        x6cVar.lat = d;
        x6cVar._long = d2;
        tLObject2.w = i2;
        tLObject2.h = i3;
        tLObject2.zoom = i4;
        tLObject2.scale = i5;
        tLObject.e = "image/png";
        tLObject.a = String.format(Locale.US, "maps_%.6f_%.6f_%d_%d_%d_%d.png", Double.valueOf(d), Double.valueOf(d2), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
        tLObject.c = new ArrayList();
        return tLObject;
    }

    public static wyf b(k3c k3cVar, int i2, int i3, int i4, int i5) {
        return a(k3cVar.lat, k3cVar._long, k3cVar.access_hash, i2, i3, i4, i5);
    }

    public static wyf c(z4d z4dVar) {
        if (z4dVar instanceof a5d) {
            ?? tLObject = new TLObject();
            a5d a5dVar = (a5d) z4dVar;
            ?? tLObject2 = new TLObject();
            tLObject.b = tLObject2;
            String str = z4dVar.url;
            tLObject.a = str;
            tLObject2.url = str;
            tLObject2.access_hash = a5dVar.access_hash;
            tLObject.d = a5dVar.size;
            tLObject.e = a5dVar.mime_type;
            tLObject.c = a5dVar.attributes;
            return tLObject;
        } else if (z4dVar instanceof b5d) {
            ?? tLObject3 = new TLObject();
            b5d b5dVar = (b5d) z4dVar;
            ?? tLObject4 = new TLObject();
            tLObject3.b = tLObject4;
            String str2 = z4dVar.url;
            tLObject3.a = str2;
            tLObject4.url = str2;
            tLObject4.access_hash = b5dVar.access_hash;
            tLObject3.d = b5dVar.size;
            tLObject3.e = b5dVar.mime_type;
            tLObject3.c = b5dVar.attributes;
            tLObject3.f = true;
            return tLObject3;
        } else {
            return null;
        }
    }
}
