package defpackage;

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class x24 {
    public static final int[] h = {aje.la, aje.lb, aje.xi, aje.ye, aje.ze, aje.Ae, aje.Be, aje.Ce};
    public boolean a;
    public boolean b;
    public hke c;
    public uwb d;
    public String e;
    public final ArrayList f;
    public final int g;

    public x24(int i, TLRPC.TL_theme tL_theme) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        String str = tL_theme.emoticon;
        this.e = str;
        this.c = new hke(str, null);
        this.d = lzh.a(str);
        w24 w24Var = new w24();
        w24Var.b = tL_theme;
        w24Var.d = 0;
        arrayList.add(w24Var);
        w24 w24Var2 = new w24();
        w24Var2.b = tL_theme;
        w24Var2.d = 1;
        arrayList.add(w24Var2);
    }

    public static x24 a(int i) {
        x24 x24Var = new x24(i);
        x24Var.e = "❌";
        x24Var.c = hke.d("❌");
        x24Var.d = lzh.a("❌");
        x24Var.b = true;
        w24 w24Var = new w24();
        w24Var.a = d(true);
        ArrayList arrayList = x24Var.f;
        arrayList.add(w24Var);
        w24 w24Var2 = new w24();
        w24Var2.a = d(false);
        arrayList.add(w24Var2);
        return x24Var;
    }

    public static x24 b(int i) {
        x24 x24Var = new x24(i);
        x24Var.e = "🏠";
        x24Var.c = hke.d("🏠");
        x24Var.d = lzh.a(x24Var.e);
        w24 w24Var = new w24();
        w24Var.a = aje.Q0("Blue");
        w24Var.e = 99;
        ArrayList arrayList = x24Var.f;
        arrayList.add(w24Var);
        w24 w24Var2 = new w24();
        w24Var2.a = aje.Q0("Day");
        w24Var2.e = 9;
        arrayList.add(w24Var2);
        w24 w24Var3 = new w24();
        w24Var3.a = aje.Q0("Night");
        w24Var3.e = 0;
        arrayList.add(w24Var3);
        w24 w24Var4 = new w24();
        w24Var4.a = aje.Q0("Dark Blue");
        w24Var4.e = 0;
        arrayList.add(w24Var4);
        return x24Var;
    }

    public static x24 c(int i, TLRPC.TL_theme tL_theme) {
        x24 x24Var = new x24(i);
        String str = tL_theme.emoticon;
        x24Var.e = str;
        x24Var.c = new hke(str, null);
        x24Var.d = lzh.a(str);
        for (int i2 = 0; i2 < tL_theme.settings.size(); i2++) {
            w24 w24Var = new w24();
            w24Var.b = tL_theme;
            w24Var.d = i2;
            x24Var.f.add(w24Var);
        }
        return x24Var;
    }

    public static zie d(boolean z) {
        zie B0;
        String string;
        if (z) {
            B0 = aje.J;
        } else {
            B0 = aje.B0();
        }
        if (z != B0.o()) {
            SharedPreferences sharedPreferences = a.b.getSharedPreferences("themeconfig", 0);
            String str = "Blue";
            if (z) {
                string = sharedPreferences.getString("lastDarkTheme", "Dark Blue");
            } else {
                string = sharedPreferences.getString("lastDayTheme", "Blue");
            }
            B0 = aje.Q0(string);
            if (B0 == null) {
                if (z) {
                    str = "Dark Blue";
                }
                B0 = aje.Q0(str);
            }
        }
        return new zie(B0);
    }

    public static int f(SparseIntArray sparseIntArray, int i) {
        if (sparseIntArray == null) {
            return aje.D0(i);
        }
        try {
            int indexOfKey = sparseIntArray.indexOfKey(i);
            if (indexOfKey >= 0) {
                return sparseIntArray.valueAt(indexOfKey);
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        return aje.D0(i);
    }

    public static void p(int i, long j, s1d s1dVar, d8f d8fVar) {
        if (s1dVar.pattern) {
            nm.h3(new mn3(i, ctf.b(s1dVar), !TextUtils.isEmpty(s1dVar.slug), s1dVar, new z72(d8fVar, (byte) 1)));
            return;
        }
        sg2.e(i);
        sg2.s.b(new tu(j, new hv0(i, j, s1dVar, d8fVar), (byte) 9));
    }

    public static void r(zie zieVar, int i) {
        String str;
        String str2;
        SparseArray sparseArray;
        yie yieVar;
        if (zieVar != null) {
            if (i < 0 || (sparseArray = zieVar.e0) == null || ((yieVar = (yie) sparseArray.get(i)) != null && !yieVar.z)) {
                if (!zieVar.k().equals("Blue") || i != 99) {
                    if (!zieVar.k().equals("Day") || i != 9) {
                        if (!zieVar.k().equals("Night") || i != 0) {
                            if (zieVar.k().equals("Dark Blue") && i == 0) {
                                return;
                            }
                            if (zieVar.o()) {
                                str = "lastDarkCustomTheme";
                                str2 = "lastDarkCustomThemeAccentId";
                            } else {
                                str = "lastDayCustomTheme";
                                str2 = "lastDayCustomThemeAccentId";
                            }
                            a.b.getSharedPreferences("themeconfig", 0).edit().putString(str, zieVar.k()).putInt(str2, i).apply();
                        }
                    }
                }
            }
        }
    }

    public final TLRPC.Document e() {
        uwb uwbVar = this.d;
        if (uwbVar instanceof wwb) {
            return goe.e(((wwb) uwbVar).gift);
        }
        if (uwbVar instanceof vwb) {
            return sy6.e0(this.g).W(((vwb) this.d).emoticon);
        }
        return null;
    }

    public final SparseIntArray g(int i, int i2) {
        yie yieVar;
        SparseIntArray sparseIntArray;
        int indexOfKey;
        zie zieVar;
        zie Q0;
        yie yieVar2;
        ArrayList arrayList = this.f;
        SparseIntArray sparseIntArray2 = ((w24) arrayList.get(i2)).f;
        if (sparseIntArray2 != null) {
            return sparseIntArray2;
        }
        zie j = j(i2);
        if (j == null) {
            int i3 = ((w24) arrayList.get(i2)).d;
            ur5 ur5Var = (ur5) arrayList.get(i2);
            TLRPC.TL_theme tL_theme = ((w24) arrayList.get(i2)).b;
            if (ur5Var != null) {
                Q0 = aje.Q0(aje.p0(((w24) ur5Var).b(i3)));
            } else {
                Q0 = aje.Q0("Blue");
            }
            if (Q0 != null) {
                zie zieVar2 = new zie(Q0);
                if (ur5Var != null) {
                    w24 w24Var = (w24) ur5Var;
                    yieVar2 = zieVar2.c(w24Var.a(), w24Var.b(i3), tL_theme, i, true);
                } else {
                    yieVar2 = null;
                }
                if (yieVar2 != null) {
                    zieVar2.u(yieVar2.a);
                }
                yieVar = yieVar2;
                j = zieVar2;
            }
            yieVar = null;
        } else {
            SparseArray sparseArray = j.e0;
            if (sparseArray != null) {
                yieVar = (yie) sparseArray.get(((w24) arrayList.get(i2)).e);
            }
            yieVar = null;
        }
        if (j == null) {
            return sparseIntArray2;
        }
        String[] strArr = new String[1];
        if (j.b != null) {
            sparseIntArray = aje.T0(new File(j.b), null, strArr);
        } else {
            String str = j.d;
            if (str != null) {
                sparseIntArray = aje.T0(null, str, strArr);
            } else {
                sparseIntArray = new SparseIntArray();
            }
        }
        int i4 = 0;
        ((w24) arrayList.get(i2)).g = strArr[0];
        if (yieVar != null) {
            SparseIntArray clone = sparseIntArray.clone();
            yieVar.d(sparseIntArray, clone);
            hke hkeVar = this.c;
            if (hkeVar != null && !TextUtils.isEmpty(hkeVar.b) && (zieVar = yieVar.b) != null && zieVar.b == null && !zieVar.o()) {
                yie.g(clone);
            }
            sparseIntArray = clone;
        }
        SparseIntArray sparseIntArray3 = aje.am;
        SparseIntArray sparseIntArray4 = new SparseIntArray();
        ((w24) arrayList.get(i2)).f = sparseIntArray4;
        while (true) {
            try {
                int[] iArr = h;
                if (i4 < iArr.length) {
                    int i5 = iArr[i4];
                    int indexOfKey2 = sparseIntArray.indexOfKey(i5);
                    if (indexOfKey2 >= 0) {
                        sparseIntArray4.put(i5, sparseIntArray.valueAt(indexOfKey2));
                    } else {
                        int i6 = sparseIntArray3.get(i5, -1);
                        if (i6 >= 0 && (indexOfKey = sparseIntArray.indexOfKey(i6)) >= 0) {
                            sparseIntArray4.put(i5, sparseIntArray.valueAt(indexOfKey));
                        }
                    }
                    i4++;
                } else {
                    return sparseIntArray4;
                }
            } catch (Exception e) {
                tg4.g(e, true);
                return sparseIntArray4;
            }
        }
    }

    public final TL_stars.TL_starGiftUnique h() {
        uwb uwbVar = this.d;
        if (uwbVar instanceof wwb) {
            TL_stars.StarGift starGift = ((wwb) uwbVar).gift;
            if (starGift instanceof TL_stars.TL_starGiftUnique) {
                return (TL_stars.TL_starGiftUnique) starGift;
            }
            return null;
        }
        return null;
    }

    public final long i(int i) {
        return ((w24) this.f.get(i)).a();
    }

    public final zie j(int i) {
        return ((w24) this.f.get(i)).a;
    }

    public final s1d k(int i) {
        w24 w24Var = (w24) this.f.get(i);
        hsc b = w24Var.b(w24Var.d);
        if (b != null) {
            return b.wallpaper;
        }
        return null;
    }

    public final void l() {
        g(0, 0);
        g(0, 1);
    }

    public final boolean m() {
        if (!this.a && !this.b) {
            return false;
        }
        return true;
    }

    public final void n(int i) {
        int i2;
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f;
            if (i3 < arrayList.size()) {
                if (arrayList.get(i3) != null) {
                    SparseIntArray g = g(i, i3);
                    ((w24) arrayList.get(i3)).h = f(g, aje.la);
                    ((w24) arrayList.get(i3)).i = f(g, aje.lb);
                    ((w24) arrayList.get(i3)).j = f(g, aje.xi);
                    ((w24) arrayList.get(i3)).k = g.get(aje.ye, 0);
                    ((w24) arrayList.get(i3)).l = g.get(aje.ze, 0);
                    ((w24) arrayList.get(i3)).m = g.get(aje.Ae, 0);
                    ((w24) arrayList.get(i3)).n = g.get(aje.Be, 0);
                    g.get(aje.Ce, 0);
                    ((w24) arrayList.get(i3)).getClass();
                    if (((w24) arrayList.get(i3)).a != null && ((w24) arrayList.get(i3)).a.k().equals("Blue")) {
                        if (((w24) arrayList.get(i3)).e >= 0) {
                            i2 = ((w24) arrayList.get(i3)).e;
                        } else {
                            i2 = ((w24) arrayList.get(i3)).a.c0;
                        }
                        if (i2 == 99) {
                            ((w24) arrayList.get(i3)).k = -2368069;
                            ((w24) arrayList.get(i3)).l = -9722489;
                            ((w24) arrayList.get(i3)).m = -2762611;
                            ((w24) arrayList.get(i3)).n = -7817084;
                        }
                    }
                }
                i3++;
            } else {
                return;
            }
        }
    }

    public final void o(int i, ResultCallback resultCallback) {
        s1d k = k(i);
        if (k == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(null);
                return;
            }
            return;
        }
        long i2 = i(i);
        p(this.g, k.id, k, new v24(resultCallback, i2, (byte) 0));
    }

    public final void q(int i, ResultCallback resultCallback) {
        s1d k = k(i);
        if (k == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(null);
                return;
            }
            return;
        }
        long i2 = i(i);
        if (i2 == 0) {
            if (resultCallback != null) {
                resultCallback.onComplete(null);
                return;
            }
            return;
        }
        Bitmap bitmap = (Bitmap) sg2.e(this.g).a.get(Long.valueOf(i2));
        if (bitmap == null) {
            bitmap = n2i.b("thumb_" + i2);
        }
        if (bitmap != null) {
            if (resultCallback != null) {
                resultCallback.onComplete(new Pair(Long.valueOf(i2), bitmap));
                return;
            }
            return;
        }
        TLRPC.Document document = k.document;
        if (document == null) {
            if (resultCallback != null) {
                resultCallback.onComplete(new Pair(Long.valueOf(i2), null));
                return;
            }
            return;
        }
        yt5 c = yt5.c(og4.y(document.thumbs, 140, false, null, false), k.document);
        ImageReceiver imageReceiver = new ImageReceiver(null);
        imageReceiver.C1 = false;
        imageReceiver.b0(c, "120_140", null, null, null, 1);
        imageReceiver.k1 = new j12(resultCallback, i2, (byte) 5);
        xt5.z().J(imageReceiver, null);
    }

    public x24(int i) {
        this.f = new ArrayList();
        this.g = i;
    }

    public x24(int i, wwb wwbVar) {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        this.g = i;
        this.a = false;
        this.e = wwbVar.gift.slug;
        this.c = hke.c(wwbVar);
        this.d = wwbVar;
        w24 w24Var = new w24();
        w24Var.c = wwbVar;
        w24Var.d = 0;
        arrayList.add(w24Var);
        w24 w24Var2 = new w24();
        w24Var2.c = wwbVar;
        w24Var2.d = 1;
        arrayList.add(w24Var2);
    }
}
