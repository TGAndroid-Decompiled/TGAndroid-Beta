package defpackage;

import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.view.View;
import java.util.Comparator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class wt7 implements Comparator {
    public final byte a;

    public wt7(byte b) {
        this.a = b;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        switch (this.a) {
            case 0:
                return Integer.compare(((fc7) obj).i1(), ((fc7) obj2).i1());
            case 1:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 2:
                int i3 = (znc.h(((Integer) obj).intValue()).Z > znc.h(((Integer) obj2).intValue()).Z ? 1 : (znc.h(((Integer) obj).intValue()).Z == znc.h(((Integer) obj2).intValue()).Z ? 0 : -1));
                if (i3 > 0) {
                    return 1;
                }
                if (i3 >= 0) {
                    return 0;
                }
                return -1;
            case 3:
                return ((TL_account.TL_businessWeeklyOpen) obj).start_minute - ((TL_account.TL_businessWeeklyOpen) obj2).start_minute;
            case 4:
                return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
            case 5:
                int i1 = jb8.i1((String) obj);
                int i12 = jb8.i1((String) obj2);
                if (i1 < i12) {
                    return -1;
                }
                if (i1 <= i12) {
                    return 0;
                }
                return 1;
            case 6:
                int i13 = jb8.i1((String) obj);
                int i14 = jb8.i1((String) obj2);
                if (i13 < i14) {
                    return -1;
                }
                if (i13 <= i14) {
                    return 0;
                }
                return 1;
            case 7:
                Drawable[] drawableArr = PhotoViewer.f9;
                return ((fc7) obj).i1() - ((fc7) obj2).i1();
            case 8:
                float f = ((ft8) obj).a;
                float f2 = ((ft8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                if (f >= f2) {
                    return 0;
                }
                return 1;
            case 9:
                return (int) ((((sw8) obj).a * 100.0f) - (((sw8) obj2).a * 100.0f));
            case 10:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 11:
                if (obj instanceof x29) {
                    i = ((x29) obj).g;
                } else if (obj instanceof ck7) {
                    i = ((ck7) obj).d;
                } else {
                    i = 0;
                }
                if (obj2 instanceof x29) {
                    i2 = ((x29) obj2).g;
                } else if (obj2 instanceof ck7) {
                    i2 = ((ck7) obj2).d;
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
            case 12:
                z39 z39Var = (z39) obj;
                z39 z39Var2 = (z39) obj2;
                boolean z = z39Var.N;
                if (z != z39Var2.N) {
                    if (!z) {
                        return -1;
                    }
                    return 1;
                }
                return Integer.compare(z39Var.b, z39Var2.b);
            case 13:
                return Double.compare(a49.j(((z39) obj).e), a49.j(((z39) obj2).e));
            case 14:
                return Float.compare(((c59) obj).t, ((c59) obj2).t);
            case 15:
                int i4 = ProfileStoriesView.t0;
                return (int) (((k69) obj2).i - ((k69) obj).i);
            case 16:
                return Long.compare(((gqa) obj).b, ((gqa) obj2).b);
            case 17:
                return ((ac9) obj).c - ((ac9) obj2).c;
            case 18:
                return (int) (wf9.j((TLObject) obj) - wf9.j((TLObject) obj2));
            case 19:
                return Float.compare(((xh9) obj).a, ((xh9) obj2).a);
            case 20:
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
            case 21:
                return ((tu9) obj).d - ((tu9) obj2).d;
            case 22:
                return ((g4a) obj2).c() - ((g4a) obj).c();
            case 23:
                return ((g4a) obj).k - ((g4a) obj2).k;
            case 24:
                return ((g4a) obj2).c() - ((g4a) obj).c();
            case 25:
                int i5 = ((k6a) obj).b;
                int i6 = ((k6a) obj2).b;
                if (i5 < i6) {
                    return 1;
                }
                if (i5 <= i6) {
                    return 0;
                }
                return -1;
            case 26:
                return bm.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
            case 27:
                int i7 = ((p8a) obj).b.out_seq_no;
                int i8 = ((p8a) obj2).b.out_seq_no;
                if (i7 > i8) {
                    return 1;
                }
                if (i7 >= i8) {
                    return 0;
                }
                return -1;
            case 28:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                if (((Float) pair.first).floatValue() > ((Float) pair2.first).floatValue()) {
                    return 1;
                }
                if (((Float) pair2.first).floatValue() <= ((Float) pair.first).floatValue()) {
                    return 0;
                }
                return -1;
            default:
                Pair pair3 = (Pair) obj;
                Pair pair4 = (Pair) obj2;
                if (((Float) pair3.first).floatValue() > ((Float) pair4.first).floatValue()) {
                    return 1;
                }
                if (((Float) pair4.first).floatValue() <= ((Float) pair3.first).floatValue()) {
                    return 0;
                }
                return -1;
        }
    }

    public wt7(Object obj, byte b) {
        this.a = b;
    }
}
