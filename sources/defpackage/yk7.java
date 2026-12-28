package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.Comparator;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Stories.ProfileStoriesView;
public final class yk7 implements Comparator {
    public final byte a;

    public yk7(byte b) {
        this.a = b;
    }

    @Override
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        switch (this.a) {
            case 0:
                TLRPC.Message message = (TLRPC.Message) obj;
                TLRPC.Message message2 = (TLRPC.Message) obj2;
                if (!xa7.s3(message.id) && !xa7.s3(message2.id)) {
                    int i7 = message.id;
                    if (i7 > 0 && (i4 = message2.id) > 0) {
                        if (i7 <= i4) {
                            if (i7 >= i4) {
                                return 0;
                            }
                            return 1;
                        }
                        return -1;
                    } else if (i7 < 0 && (i3 = message2.id) < 0) {
                        if (i7 >= i3) {
                            if (i7 <= i3) {
                                return 0;
                            }
                            return 1;
                        }
                        return -1;
                    } else {
                        int i8 = message.date;
                        int i9 = message2.date;
                        if (i8 <= i9) {
                            if (i8 >= i9) {
                                return 0;
                            }
                            return 1;
                        }
                        return -1;
                    }
                }
                int i10 = message.date;
                int i11 = message2.date;
                if (i10 <= i11) {
                    if (i10 >= i11) {
                        if (!xa7.s3(message.id) || xa7.s3(message2.id)) {
                            if ((xa7.s3(message.id) || !xa7.s3(message2.id)) && (i = message.id) <= (i2 = message2.id)) {
                                if (i >= i2) {
                                    return 0;
                                }
                            }
                        }
                    }
                    return 1;
                }
                return -1;
            case 1:
                ((rwe) obj).getClass();
                ((rwe) obj2).getClass();
                return 0;
            case 2:
                return Integer.compare(((xa7) obj).j1(), ((xa7) obj2).j1());
            case 3:
                return Integer.compare(((View) obj).getTop(), ((View) obj2).getTop());
            case 4:
                int i12 = (b6f.h(((Integer) obj).intValue()).c0 > b6f.h(((Integer) obj2).intValue()).c0 ? 1 : (b6f.h(((Integer) obj).intValue()).c0 == b6f.h(((Integer) obj2).intValue()).c0 ? 0 : -1));
                if (i12 > 0) {
                    return 1;
                }
                if (i12 >= 0) {
                    return 0;
                }
                return -1;
            case 5:
                return ((bsb) obj).start_minute - ((bsb) obj2).start_minute;
            case 6:
                return ((Integer) obj2).intValue() - ((Integer) obj).intValue();
            case 7:
                int p1 = u98.p1((String) obj);
                int p12 = u98.p1((String) obj2);
                if (p1 < p12) {
                    return -1;
                }
                if (p1 <= p12) {
                    return 0;
                }
                return 1;
            case 8:
                int p13 = u98.p1((String) obj);
                int p14 = u98.p1((String) obj2);
                if (p13 < p14) {
                    return -1;
                }
                if (p13 <= p14) {
                    return 0;
                }
                return 1;
            case 9:
                Drawable[] drawableArr = PhotoViewer.i9;
                return ((xa7) obj).j1() - ((xa7) obj2).j1();
            case 10:
                float f = ((er8) obj).a;
                float f2 = ((er8) obj2).a;
                if (f > f2) {
                    return -1;
                }
                if (f >= f2) {
                    return 0;
                }
                return 1;
            case 11:
                return (int) ((((pu8) obj).a * 100.0f) - (((pu8) obj2).a * 100.0f));
            case 12:
                return (int) (((View) obj).getY() - ((View) obj2).getY());
            case 13:
                if (obj instanceof r09) {
                    i5 = ((r09) obj).g;
                } else if (obj instanceof ui7) {
                    i5 = ((ui7) obj).d;
                } else {
                    i5 = 0;
                }
                if (obj2 instanceof r09) {
                    i6 = ((r09) obj2).g;
                } else if (obj2 instanceof ui7) {
                    i6 = ((ui7) obj2).d;
                } else {
                    i6 = 0;
                }
                if (i5 < i6) {
                    return -1;
                }
                if (i5 <= i6) {
                    return 0;
                }
                return 1;
            case 14:
                t19 t19Var = (t19) obj;
                t19 t19Var2 = (t19) obj2;
                boolean z = t19Var.N;
                if (z != t19Var2.N) {
                    if (!z) {
                        return -1;
                    }
                    return 1;
                }
                return Integer.compare(t19Var.b, t19Var2.b);
            case 15:
                return Double.compare(u19.j(((t19) obj).e), u19.j(((t19) obj2).e));
            case 16:
                return Float.compare(((u29) obj).t, ((u29) obj2).t);
            case 17:
                int i13 = ProfileStoriesView.w0;
                return (int) (((z39) obj2).i - ((z39) obj).i);
            case 18:
                return Long.compare(((ena) obj).b, ((ena) obj2).b);
            case 19:
                return ((p99) obj).c - ((p99) obj2).c;
            case 20:
                return (int) (jd9.j((TLObject) obj) - jd9.j((TLObject) obj2));
            case 21:
                return Float.compare(((gf9) obj).a, ((gf9) obj2).a);
            case 22:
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
            case 23:
                return ((yr9) obj).d - ((yr9) obj2).d;
            case 24:
                return Long.compare(((sv9) obj).b, ((sv9) obj2).b);
            case 25:
                return Long.compare(((k1d) obj).pts, ((k1d) obj2).pts);
            case 26:
                return ((r1a) obj2).c() - ((r1a) obj).c();
            case 27:
                return ((r1a) obj).k - ((r1a) obj2).k;
            case 28:
                return ((r1a) obj2).c() - ((r1a) obj).c();
            default:
                int i14 = ((t3a) obj).b;
                int i15 = ((t3a) obj2).b;
                if (i14 < i15) {
                    return 1;
                }
                if (i14 <= i15) {
                    return 0;
                }
                return -1;
        }
    }
}
