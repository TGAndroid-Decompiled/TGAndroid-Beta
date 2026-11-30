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
public final class xo7 implements Comparator {
    public final byte a;

    public xo7(byte b) {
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
                int i3 = (wec.h(((Integer) obj).intValue()).Z > wec.h(((Integer) obj2).intValue()).Z ? 1 : (wec.h(((Integer) obj).intValue()).Z == wec.h(((Integer) obj2).intValue()).Z ? 0 : -1));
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
                int g1 = g48.g1((String) obj);
                int g12 = g48.g1((String) obj2);
                if (g1 < g12) {
                    return -1;
                }
                if (g1 <= g12) {
                    return 0;
                }
                return 1;
            case 5:
                int g13 = g48.g1((String) obj);
                int g14 = g48.g1((String) obj2);
                if (g13 < g14) {
                    return -1;
                }
                if (g13 <= g14) {
                    return 0;
                }
                return 1;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                return ((a77) obj).e1() - ((a77) obj2).e1();
            case 7:
                float f = ((dm8) obj).a;
                float f2 = ((dm8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                if (f >= f2) {
                    return 0;
                }
                return 1;
            case 8:
                return (int) ((((pp8) obj).a * 100.0f) - (((pp8) obj2).a * 100.0f));
            case 9:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 10:
                if (obj instanceof tv8) {
                    i = ((tv8) obj).g;
                } else if (obj instanceof re7) {
                    i = ((re7) obj).d;
                } else {
                    i = 0;
                }
                if (obj2 instanceof tv8) {
                    i2 = ((tv8) obj2).g;
                } else if (obj2 instanceof re7) {
                    i2 = ((re7) obj2).d;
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
                return (int) (((xy8) obj2).i - ((xy8) obj).i);
            case 12:
                return Long.compare(((pia) obj).b, ((pia) obj2).b);
            case 13:
                return ((o49) obj).c - ((o49) obj2).c;
            case 14:
                return (int) (l89.j((TLObject) obj) - l89.j((TLObject) obj2));
            case 15:
                return Float.compare(((na9) obj).a, ((na9) obj2).a);
            case 16:
                return ((pn9) obj).d - ((pn9) obj2).d;
            case 17:
                return ((dx9) obj2).c() - ((dx9) obj).c();
            case 18:
                return ((dx9) obj).k - ((dx9) obj2).k;
            case 19:
                return ((dx9) obj2).c() - ((dx9) obj).c();
            case 20:
                int i5 = ((hz9) obj).b;
                int i6 = ((hz9) obj2).b;
                if (i5 < i6) {
                    return 1;
                }
                if (i5 <= i6) {
                    return 0;
                }
                return -1;
            case 21:
                return hl.A(((TLRPC.Message) obj).seq_out, ((TLRPC.Message) obj2).seq_out);
            case 22:
                int i7 = ((n1a) obj).b.out_seq_no;
                int i8 = ((n1a) obj2).b.out_seq_no;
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
                return ((h80) ((nz2) obj)).a.compareTo(((h80) ((nz2) obj2)).a);
            case 26:
                int i9 = (wec.h(((Integer) obj).intValue()).Z > wec.h(((Integer) obj2).intValue()).Z ? 1 : (wec.h(((Integer) obj).intValue()).Z == wec.h(((Integer) obj2).intValue()).Z ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 27:
                int i10 = ((sha) obj).c;
                int i11 = ((sha) obj2).c;
                if (i10 < i11) {
                    return 1;
                }
                if (i10 <= i11) {
                    return 0;
                }
                return -1;
            case 28:
                pia piaVar = (pia) obj;
                pia piaVar2 = (pia) obj2;
                pia piaVar3 = qia.x1;
                long j2 = 0;
                if (piaVar3 == piaVar) {
                    j = -200000;
                } else {
                    j = 0;
                }
                if (!piaVar.d) {
                    j += 100000;
                }
                if (piaVar3 == piaVar2) {
                    j2 = -200000;
                }
                if (!piaVar2.d) {
                    j2 += 100000;
                }
                return Long.compare(piaVar.b + j, piaVar2.b + j2);
            default:
                return ((yla) obj2).c - ((yla) obj).c;
        }
    }

    public xo7(Object obj, byte b) {
        this.a = b;
    }
}
