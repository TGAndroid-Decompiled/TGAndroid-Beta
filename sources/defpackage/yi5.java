package defpackage;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
public final class yi5 extends xe9 {
    public final Context c;
    public ArrayList d = new ArrayList();
    public ArrayList e = new ArrayList();
    public ti5 f;
    public String h;
    public int n;
    public final zi5 r;

    public yi5(zi5 zi5Var, Context context) {
        this.r = zi5Var;
        this.c = context;
        C(true);
    }

    @Override
    public final boolean D(zf9 zf9Var) {
        if (d(zf9Var.b()) == 0) {
            return true;
        }
        return false;
    }

    public final void E(String str) {
        zi5 zi5Var = this.r;
        if (zi5Var.O) {
            boolean isEmpty = TextUtils.isEmpty(str);
            ye9 ye9Var = zi5Var.d;
            if (!isEmpty) {
                hxb.h(jwb.d6, zi5Var.getResourceProvider(), ye9Var);
            } else {
                ye9Var.setBackground(null);
            }
        }
        if (this.n != 0) {
            zi5Var.getConnectionsManager().cancelRequest(this.n, true);
            this.n = 0;
        }
        ti5 ti5Var = this.f;
        if (ti5Var != null) {
            am.r(ti5Var);
            this.f = null;
        }
        this.h = null;
        int b = b();
        if (b > 0) {
            this.d.clear();
            this.e.clear();
            q(0, b);
        }
        boolean isEmpty2 = TextUtils.isEmpty(str);
        gbb gbbVar = zi5Var.b;
        if (isEmpty2) {
            gbbVar.setVisibility(8);
            zi5Var.b.e(false, true);
            return;
        }
        int visibility = gbbVar.getVisibility();
        gbb gbbVar2 = zi5Var.b;
        if (visibility != 0) {
            gbbVar2.setVisibility(0);
            zi5Var.b.e(true, false);
        } else {
            gbbVar2.e(true, true);
        }
        ti5 ti5Var2 = new ti5(this, str, (byte) 3);
        this.f = ti5Var2;
        am.g3(ti5Var2, 300L);
    }

    @Override
    public final int b() {
        return this.e.size() + this.d.size() + (!this.e.isEmpty());
    }

    @Override
    public final long c(int i) {
        ArrayList arrayList;
        if (d(i) == 0) {
            if (i > this.d.size()) {
                arrayList = this.e;
            } else {
                arrayList = this.d;
            }
            if (i > this.d.size()) {
                i = (i - this.d.size()) - 1;
            }
            return ((TLRPC.TL_messages_stickerSet) arrayList.get(i)).set.id;
        }
        return -1L;
    }

    @Override
    public final int d(int i) {
        if (this.d.size() == i) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(zf9 zf9Var, int i) {
        boolean z;
        ArrayList arrayList;
        boolean z2;
        String str;
        long j;
        String str2;
        if (d(i) != 0) {
            return;
        }
        boolean z3 = true;
        if (i > this.d.size()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            arrayList = this.e;
            i = (i - this.d.size()) - 1;
        } else {
            arrayList = this.d;
        }
        xbb xbbVar = (xbb) zf9Var.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i);
        if (i != arrayList.size() - 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        xbbVar.d(tL_messages_stickerSet, z2, !z);
        String str3 = this.h;
        if (str3 != null) {
            str = str3.toLowerCase(Locale.ROOT);
        } else {
            str = "";
        }
        zi5 zi5Var = this.r;
        ewb resourceProvider = zi5Var.getResourceProvider();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        String str4 = stickerSet.title;
        Locale locale = Locale.ROOT;
        int indexOf = str4.toLowerCase(locale).indexOf(str);
        if (indexOf != -1) {
            SpannableString spannableString = new SpannableString(stickerSet.title);
            spannableString.setSpan(new pr4(jwb.q6, resourceProvider), indexOf, str.length() + indexOf, 0);
            xbbVar.b.setText(spannableString);
        }
        int indexOf2 = stickerSet.short_name.toLowerCase(locale).indexOf(str);
        if (indexOf2 != -1) {
            if (stickerSet.emojis) {
                str2 = "t.me/addemoji/";
            } else {
                str2 = "t.me/addstickers/";
            }
            int length = str2.length() + indexOf2;
            SpannableString spannableString2 = new SpannableString(str2 + stickerSet.short_name);
            spannableString2.setSpan(new pr4(jwb.q6, resourceProvider), length, str.length() + length, 0);
            xbbVar.c.setText(spannableString2);
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = zi5Var.r;
        if (tL_messages_stickerSet2 != null) {
            j = tL_messages_stickerSet2.set.id;
        } else if (zi5Var.e0(zi5Var.w) != null) {
            j = zi5Var.e0(zi5Var.w).id;
        } else {
            j = 0;
        }
        if (tL_messages_stickerSet.set.id != j) {
            z3 = false;
        }
        xbbVar.b(z3, false);
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        xbb xbbVar;
        int i2;
        if (i != 0) {
            int i3 = jwb.B6;
            zi5 zi5Var = this.r;
            yk5 yk5Var = new yk5(this.c, i3, 21, 0, 0, false, false, zi5Var.getResourceProvider());
            if (zi5Var.O) {
                i2 = 2131752078;
            } else {
                i2 = 2131752077;
            }
            yk5Var.setText(jh6.M0(i2, null));
            xbbVar = yk5Var;
        } else {
            xbb xbbVar2 = new xbb(this.c, 3);
            hxb.h(jwb.d6, null, xbbVar2);
            xbbVar = xbbVar2;
        }
        xbbVar.setLayoutParams(new lf9(-1, -2));
        return new zf9(xbbVar);
    }
}
