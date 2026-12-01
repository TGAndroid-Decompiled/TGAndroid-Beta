package defpackage;

import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.view.View;
import java.util.Comparator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class zp7 implements Comparator {
    public final byte a;

    public zp7(byte b) {
        this.a = b;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        long j;
        switch (this.a) {
            case 0:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 1:
                int i3 = (dgc.h(((Integer) obj).intValue()).Z > dgc.h(((Integer) obj2).intValue()).Z ? 1 : (dgc.h(((Integer) obj).intValue()).Z == dgc.h(((Integer) obj2).intValue()).Z ? 0 : -1));
                if (i3 > 0) {
                    return 1;
                }
                if (i3 >= 0) {
                    return 0;
                }
                return -1;
            case 2:
                return ((TL_account.TL_businessWeeklyOpen) obj).start_minute - ((TL_account.TL_businessWeeklyOpen) obj2).start_minute;
            case 3:
                return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
            case 4:
                int h1 = l58.h1((String) obj);
                int h12 = l58.h1((String) obj2);
                if (h1 < h12) {
                    return -1;
                }
                if (h1 <= h12) {
                    return 0;
                }
                return 1;
            case 5:
                int h13 = l58.h1((String) obj);
                int h14 = l58.h1((String) obj2);
                if (h13 < h14) {
                    return -1;
                }
                if (h13 <= h14) {
                    return 0;
                }
                return 1;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                return ((z77) obj).e1() - ((z77) obj2).e1();
            case 7:
                float f = ((jn8) obj).a;
                float f2 = ((jn8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                if (f >= f2) {
                    return 0;
                }
                return 1;
            case 8:
                return (int) ((((uq8) obj).a * 100.0f) - (((uq8) obj2).a * 100.0f));
            case 9:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 10:
                if (obj instanceof xw8) {
                    i = ((xw8) obj).g;
                } else if (obj instanceof sf7) {
                    i = ((sf7) obj).d;
                } else {
                    i = 0;
                }
                if (obj2 instanceof xw8) {
                    i2 = ((xw8) obj2).g;
                } else if (obj2 instanceof sf7) {
                    i2 = ((sf7) obj2).d;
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
            case 11:
                int i4 = ProfileStoriesView.t0;
                return (int) (((b09) obj2).i - ((b09) obj).i);
            case 12:
                return Long.compare(((vja) obj).b, ((vja) obj2).b);
            case 13:
                return ((s59) obj).c - ((s59) obj2).c;
            case 14:
                return (int) (p99.j((TLObject) obj) - p99.j((TLObject) obj2));
            case 15:
                return Float.compare(((qb9) obj).a, ((qb9) obj2).a);
            case 16:
                return ((uo9) obj).d - ((uo9) obj2).d;
            case 17:
                return ((gy9) obj2).c() - ((gy9) obj).c();
            case 18:
                return ((gy9) obj).k - ((gy9) obj2).k;
            case 19:
                return ((gy9) obj2).c() - ((gy9) obj).c();
            case 20:
                int i5 = ((k0a) obj).b;
                int i6 = ((k0a) obj2).b;
                if (i5 < i6) {
                    return 1;
                }
                if (i5 <= i6) {
                    return 0;
                }
                return -1;
            case 21:
                return gl.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
            case 22:
                int i7 = ((q2a) obj).b.out_seq_no;
                int i8 = ((q2a) obj2).b.out_seq_no;
                if (i7 > i8) {
                    return 1;
                }
                if (i7 >= i8) {
                    return 0;
                }
                return -1;
            case 23:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                if (((Float) pair.first).floatValue() > ((Float) pair2.first).floatValue()) {
                    return 1;
                }
                if (((Float) pair2.first).floatValue() <= ((Float) pair.first).floatValue()) {
                    return 0;
                }
                return -1;
            case 24:
                Pair pair3 = (Pair) obj;
                Pair pair4 = (Pair) obj2;
                if (((Float) pair3.first).floatValue() > ((Float) pair4.first).floatValue()) {
                    return 1;
                }
                if (((Float) pair4.first).floatValue() <= ((Float) pair3.first).floatValue()) {
                    return 0;
                }
                return -1;
            case 25:
                return ((r80) ((g03) obj)).a.compareTo(((r80) ((g03) obj2)).a);
            case 26:
                int i9 = (dgc.h(((Integer) obj).intValue()).Z > dgc.h(((Integer) obj2).intValue()).Z ? 1 : (dgc.h(((Integer) obj).intValue()).Z == dgc.h(((Integer) obj2).intValue()).Z ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 27:
                int i10 = ((yia) obj).c;
                int i11 = ((yia) obj2).c;
                if (i10 < i11) {
                    return 1;
                }
                if (i10 <= i11) {
                    return 0;
                }
                return -1;
            case 28:
                vja vjaVar = (vja) obj;
                vja vjaVar2 = (vja) obj2;
                vja vjaVar3 = wja.x1;
                long j2 = 0;
                if (vjaVar3 == vjaVar) {
                    j = -200000;
                } else {
                    j = 0;
                }
                if (!vjaVar.d) {
                    j += 100000;
                }
                if (vjaVar3 == vjaVar2) {
                    j2 = -200000;
                }
                if (!vjaVar2.d) {
                    j2 += 100000;
                }
                return Long.compare(vjaVar.b + j, vjaVar2.b + j2);
            default:
                return ((ena) obj2).c - ((ena) obj).c;
        }
    }

    public zp7(Object obj, byte b) {
        this.a = b;
    }
}
