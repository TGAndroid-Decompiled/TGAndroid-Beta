package defpackage;

import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public abstract class ze8 {
    public static void a(TLRPC.Photo photo, s8d s8dVar, boolean z) {
        ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
        boolean z2 = false;
        TLRPC.PhotoSize y = le4.y(arrayList, 100, false, null, false);
        TLRPC.PhotoSize y2 = le4.y(arrayList, 1000, false, null, false);
        s8dVar.flags |= 32;
        ?? tLObject = new TLObject();
        s8dVar.photo = tLObject;
        tLObject.personal = z;
        tLObject.photo_id = photo.id;
        ArrayList<dbd> arrayList2 = photo.video_sizes;
        if (arrayList2 != null && arrayList2.size() > 0) {
            z2 = true;
        }
        tLObject.has_video = z2;
        if (y != null) {
            s8dVar.photo.photo_small = y.location;
        }
        if (y2 != null) {
            s8dVar.photo.photo_big = y2.location;
        }
    }

    public static void b(int i, TLRPC.Photo photo, TLRPC.Photo photo2) {
        TLRPC.PhotoSize y = le4.y(photo.sizes, 100, false, null, false);
        TLRPC.PhotoSize y2 = le4.y(photo.sizes, 1000, false, null, false);
        TLRPC.PhotoSize y3 = le4.y(photo2.sizes, 100, false, null, false);
        TLRPC.PhotoSize y4 = le4.y(photo2.sizes, 1000, false, null, false);
        if (y3 != null && y != null) {
            le4.I(i);
            File M = le4.M(y3, null, true, true);
            le4.I(i);
            le4.M(y, null, true, true).renameTo(M);
            StringBuilder sb = new StringBuilder();
            sb.append(y.location.volume_id);
            sb.append("_");
            String l = loa.l(sb, y.location.local_id, "@50_50");
            StringBuilder sb2 = new StringBuilder();
            sb2.append(y3.location.volume_id);
            sb2.append("_");
            sq5.z().P(l, loa.l(sb2, y3.location.local_id, "@50_50"), tq5.j(y, photo));
        }
        if (y4 != null && y2 != null) {
            le4.I(i);
            File M2 = le4.M(y4, null, true, true);
            le4.I(i);
            le4.M(y2, null, true, true).renameTo(M2);
            StringBuilder sb3 = new StringBuilder();
            sb3.append(y2.location.volume_id);
            sb3.append("_");
            String l2 = loa.l(sb3, y2.location.local_id, "@150_150");
            StringBuilder sb4 = new StringBuilder();
            sb4.append(y4.location.volume_id);
            sb4.append("_");
            sq5.z().P(l2, loa.l(sb4, y4.location.local_id, "@150_150"), tq5.j(y2, photo));
        }
    }
}
