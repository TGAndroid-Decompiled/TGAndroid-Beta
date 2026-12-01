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
public final class wp7 implements Comparator {
    public final byte a;

    public wp7(byte b) {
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
                int i3 = (yfc.h(((Integer) obj).intValue()).Z > yfc.h(((Integer) obj2).intValue()).Z ? 1 : (yfc.h(((Integer) obj).intValue()).Z == yfc.h(((Integer) obj2).intValue()).Z ? 0 : -1));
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
                int g1 = h58.g1((String) obj);
                int g12 = h58.g1((String) obj2);
                if (g1 < g12) {
                    return -1;
                }
                if (g1 <= g12) {
                    return 0;
                }
                return 1;
            case 5:
                int g13 = h58.g1((String) obj);
                int g14 = h58.g1((String) obj2);
                if (g13 < g14) {
                    return -1;
                }
                if (g13 <= g14) {
                    return 0;
                }
                return 1;
            case 6:
                Drawable[] drawableArr = PhotoViewer.e9;
                return ((z77) obj).e1() - ((z77) obj2).e1();
            case 7:
                float f = ((fn8) obj).a;
                float f2 = ((fn8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                if (f >= f2) {
                    return 0;
                }
                return 1;
            case 8:
                return (int) ((((qq8) obj).a * 100.0f) - (((qq8) obj2).a * 100.0f));
            case 9:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 10:
                if (obj instanceof tw8) {
                    i = ((tw8) obj).g;
                } else if (obj instanceof sf7) {
                    i = ((sf7) obj).d;
                } else {
                    i = 0;
                }
                if (obj2 instanceof tw8) {
                    i2 = ((tw8) obj2).g;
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
                return (int) (((xz8) obj2).i - ((xz8) obj).i);
            case 12:
                return Long.compare(((rja) obj).b, ((rja) obj2).b);
            case 13:
                return ((n59) obj).c - ((n59) obj2).c;
            case 14:
                return (int) (l99.j((TLObject) obj) - l99.j((TLObject) obj2));
            case 15:
                return Float.compare(((mb9) obj).a, ((mb9) obj2).a);
            case 16:
                return ((po9) obj).d - ((po9) obj2).d;
            case 17:
                return ((cy9) obj2).c() - ((cy9) obj).c();
            case 18:
                return ((cy9) obj).k - ((cy9) obj2).k;
            case 19:
                return ((cy9) obj2).c() - ((cy9) obj).c();
            case 20:
                int i5 = ((g0a) obj).b;
                int i6 = ((g0a) obj2).b;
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
                int i7 = ((m2a) obj).b.out_seq_no;
                int i8 = ((m2a) obj2).b.out_seq_no;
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
                int i9 = (yfc.h(((Integer) obj).intValue()).Z > yfc.h(((Integer) obj2).intValue()).Z ? 1 : (yfc.h(((Integer) obj).intValue()).Z == yfc.h(((Integer) obj2).intValue()).Z ? 0 : -1));
                if (i9 > 0) {
                    return 1;
                }
                if (i9 >= 0) {
                    return 0;
                }
                return -1;
            case 27:
                int i10 = ((uia) obj).c;
                int i11 = ((uia) obj2).c;
                if (i10 < i11) {
                    return 1;
                }
                if (i10 <= i11) {
                    return 0;
                }
                return -1;
            case 28:
                rja rjaVar = (rja) obj;
                rja rjaVar2 = (rja) obj2;
                rja rjaVar3 = sja.x1;
                long j2 = 0;
                if (rjaVar3 == rjaVar) {
                    j = -200000;
                } else {
                    j = 0;
                }
                if (!rjaVar.d) {
                    j += 100000;
                }
                if (rjaVar3 == rjaVar2) {
                    j2 = -200000;
                }
                if (!rjaVar2.d) {
                    j2 += 100000;
                }
                return Long.compare(rjaVar.b + j, rjaVar2.b + j2);
            default:
                return ((bna) obj2).c - ((bna) obj).c;
        }
    }

    public wp7(Object obj, byte b) {
        this.a = b;
    }
}
