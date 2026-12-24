package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.Comparator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_videomessage;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class wv7 implements Comparator {
    public final byte a;

    public wv7(byte b) {
        this.a = b;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
                ((mmc) obj).getClass();
                ((mmc) obj2).getClass();
                return 0;
            case 1:
                return Integer.compare(((fi7) obj).i1(), ((fi7) obj2).i1());
            case 2:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 3:
                int i3 = (hwc.h(((Integer) obj).intValue()).c0 > hwc.h(((Integer) obj2).intValue()).c0 ? 1 : (hwc.h(((Integer) obj).intValue()).c0 == hwc.h(((Integer) obj2).intValue()).c0 ? 0 : -1));
                if (i3 > 0) {
                    return 1;
                }
                if (i3 >= 0) {
                    return 0;
                }
                return -1;
            case 4:
                return ((TL_account.TL_businessWeeklyOpen) obj).start_minute - ((TL_account.TL_businessWeeklyOpen) obj2).start_minute;
            case 5:
                return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
            case 6:
                int p1 = wh8.p1((String) obj);
                int p12 = wh8.p1((String) obj2);
                if (p1 < p12) {
                    return -1;
                }
                if (p1 <= p12) {
                    return 0;
                }
                return 1;
            case 7:
                int p13 = wh8.p1((String) obj);
                int p14 = wh8.p1((String) obj2);
                if (p13 < p14) {
                    return -1;
                }
                if (p13 <= p14) {
                    return 0;
                }
                return 1;
            case 8:
                Drawable[] drawableArr = PhotoViewer.i9;
                return ((fi7) obj).i1() - ((fi7) obj2).i1();
            case 9:
                float f = ((tz8) obj).a;
                float f2 = ((tz8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                if (f >= f2) {
                    return 0;
                }
                return 1;
            case 10:
                return (int) ((((g39) obj).a * 100.0f) - (((g39) obj2).a * 100.0f));
            case 11:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 12:
                if (obj instanceof p99) {
                    i = ((p99) obj).g;
                } else if (obj instanceof cq7) {
                    i = ((cq7) obj).d;
                } else {
                    i = 0;
                }
                if (obj2 instanceof p99) {
                    i2 = ((p99) obj2).g;
                } else if (obj2 instanceof cq7) {
                    i2 = ((cq7) obj2).d;
                } else {
                    i2 = 0;
                }
                if (i < i2) {
                    return -1;
                }
                if (i <= i2) {
                    return 0;
                }
                return 1;
            case 13:
                qa9 qa9Var = (qa9) obj;
                qa9 qa9Var2 = (qa9) obj2;
                boolean z = qa9Var.N;
                if (z != qa9Var2.N) {
                    if (!z) {
                        return -1;
                    }
                    return 1;
                }
                return Integer.compare(qa9Var.b, qa9Var2.b);
            case 14:
                return Double.compare(ra9.j(((qa9) obj).e), ra9.j(((qa9) obj2).e));
            case 15:
                return Float.compare(((tb9) obj).t, ((tb9) obj2).t);
            case 16:
                int i4 = ProfileStoriesView.w0;
                return (int) (((zc9) obj2).i - ((zc9) obj).i);
            case 17:
                return Long.compare(((xxa) obj).b, ((xxa) obj2).b);
            case 18:
                return ((ui9) obj).c - ((ui9) obj2).c;
            case 19:
                return (int) (qm9.j((TLObject) obj) - qm9.j((TLObject) obj2));
            case 20:
                return Float.compare(((qo9) obj).a, ((qo9) obj2).a);
            case 21:
                TL_stars.StarGift starGift = (TL_stars.StarGift) obj;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) obj2;
                boolean z2 = starGift.is_new;
                if (z2 != starGift2.is_new) {
                    if (z2) {
                        return -1;
                    }
                    return 1;
                }
                return Long.compare(starGift2.id, starGift.id);
            case 22:
                return ((m1a) obj).d - ((m1a) obj2).d;
            case 23:
                return Long.compare(((h5a) obj).b, ((h5a) obj2).b);
            case 24:
                return Long.compare(((TL_videomessage.TL_videoMessageTrackEvent) obj).pts, ((TL_videomessage.TL_videoMessageTrackEvent) obj2).pts);
            case 25:
                return ((pba) obj2).c() - ((pba) obj).c();
            case 26:
                return ((pba) obj).k - ((pba) obj2).k;
            case 27:
                return ((pba) obj2).c() - ((pba) obj).c();
            case 28:
                int i5 = ((uda) obj).b;
                int i6 = ((uda) obj2).b;
                if (i5 < i6) {
                    return 1;
                }
                if (i5 <= i6) {
                    return 0;
                }
                return -1;
            default:
                return cn.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
        }
    }
}
