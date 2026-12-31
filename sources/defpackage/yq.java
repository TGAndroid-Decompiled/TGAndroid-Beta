package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.LruCache;
import android.util.SparseArray;
import android.widget.ImageView;
import java.io.IOException;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public class yq implements gk0, jv4, sha, p23 {
    public final byte a;
    public int b;
    public Object c;
    public Object d;

    public yq(int i, byte b) {
        this.a = b;
        switch (b) {
            case 20:
                this.c = new LruCache(100);
                this.d = new HashMap();
                this.b = i;
                return;
            case 21:
                this.c = new HashMap();
                this.d = new HashMap();
                this.b = i;
                return;
            default:
                this.c = new Object[i << 1];
                this.b = 0;
                return;
        }
    }

    public static defpackage.yq h(android.content.res.Resources r28, int r29, android.content.res.Resources.Theme r30) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yq.h(android.content.res.Resources, int, android.content.res.Resources$Theme):yq");
    }

    public static void k(Canvas canvas, en enVar, jy3 jy3Var, float f) {
        if (enVar != null) {
            enVar.setAlpha((int) (f * 255.0f));
            enVar.draw(canvas);
        } else if (jy3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = jy3Var.f;
            canvas.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), jy3Var.f.w());
            jy3Var.f.setAlpha(f);
            jy3Var.f.g(canvas);
            canvas.restore();
        }
    }

    public final i0f A(String str, String str2, yjf yjfVar) {
        TLMethod<?> tLMethod;
        hif hifVar;
        HashMap hashMap = (HashMap) this.d;
        LruCache lruCache = (LruCache) this.c;
        if (TextUtils.isEmpty(str2) && (hifVar = (hif) lruCache.get(str)) != null) {
            long j = hifVar.a;
            if (System.currentTimeMillis() - hifVar.b < 3600000) {
                yjfVar.a(Long.valueOf(j));
                qe4.b("resolve username from cache " + str + " " + j);
                return null;
            }
            lruCache.remove(str);
        }
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList != null) {
            arrayList.add(yjfVar);
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(yjfVar);
        hashMap.put(str, arrayList2);
        Typeface typeface = pm.a;
        try {
            Double.parseDouble(str);
            ?? tLMethod2 = new TLMethod();
            tLMethod2.phone = str;
            tLMethod = tLMethod2;
        } catch (NumberFormatException unused) {
            ?? tLMethod3 = new TLMethod();
            tLMethod3.username = str;
            if (!TextUtils.isEmpty(str2)) {
                tLMethod3.referer = str2;
            }
            tLMethod = tLMethod3;
        }
        return new i0f(this, str, ConnectionsManager.getInstance(this.b).sendRequest(tLMethod, new boa(this, str, (byte) 26)), (byte) 3);
    }

    public final void B(int i) {
        C(i, 200L, t43.f);
    }

    public final void C(int i, long j, t43 t43Var) {
        ValueAnimator valueAnimator = (ValueAnimator) this.c;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) this.c).cancel();
        }
        int[] iArr = new int[1];
        this.b = 0;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i);
        this.c = ofInt;
        ofInt.addUpdateListener(new tl(this, iArr, (byte) 27));
        ((ValueAnimator) this.c).addListener(new fc4(this, i, iArr, (byte) 1));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(t43Var);
        ((ValueAnimator) this.c).start();
    }

    public final void D(s8d s8dVar, s8d s8dVar2) {
        String str;
        LruCache lruCache = (LruCache) this.c;
        if (s8dVar != null && s8dVar2 != null && (str = s8dVar.username) != null && !TextUtils.equals(str, s8dVar2.username)) {
            lruCache.remove(s8dVar.username);
            String str2 = s8dVar2.username;
            if (str2 != null) {
                lruCache.put(str2, new hif(s8dVar2.id));
            }
        }
    }

    public final void E(long j, int i, long j2) {
        ax6 ax6Var = new ax6(1, i, null, 3, null, pjf.n0(j), pjf.n0(j2));
        k37 k37Var = (k37) this.c;
        k37Var.getClass();
        i(new qu2(this, k37Var, ax6Var, (byte) 18));
    }

    public final void G(String str, sa4 sa4Var) {
        Object[] objArr = (Object[]) this.c;
        int length = objArr.length;
        int i = (this.b + 1) << 1;
        if (i > length) {
            if (i >= 0) {
                int i2 = length + (length >> 1) + 1;
                if (i2 < i) {
                    i2 = Integer.highestOneBit(i - 1) << 1;
                }
                if (i2 < 0) {
                    i2 = Integer.MAX_VALUE;
                }
                objArr = Arrays.copyOf(objArr, i2);
                this.c = objArr;
            } else {
                xi7.j("cannot store more than MAX_VALUE elements");
                return;
            }
        }
        int i3 = this.b;
        int i4 = i3 << 1;
        objArr[i4] = str;
        objArr[i4 + 1] = sa4Var;
        this.b = i3 + 1;
    }

    @Override
    public final boolean I() {
        rq7 rq7Var = (rq7) this.d;
        rq7Var.O1(rq7Var.M0(this.b, (z77) this.c, "forward", "copy_link"));
        return false;
    }

    public final void a(int i, int i2) {
        boolean z;
        Bitmap bitmap;
        int i3 = (i2 << 16) + i;
        if (this.b != i3) {
            z = true;
        } else {
            z = false;
        }
        this.b = i3;
        for (int i4 = 0; i4 < zl0.y; i4++) {
            if (z || (bitmap = ((Bitmap[]) this.d)[i4]) == null || bitmap.isRecycled()) {
                Bitmap bitmap2 = ((Bitmap[]) this.d)[i4];
                if (bitmap2 != null) {
                    Utilities.e.b(new vl0(bitmap2, (byte) 0));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            or5[] or5VarArr = (or5[]) this.c;
            if (or5VarArr[i4] == null) {
                or5VarArr[i4] = new or5((i2 * i) << 1);
            }
        }
    }

    @Override
    public final fk0 b(ec3 ec3Var, long j) {
        long j2;
        switch (this.a) {
            case 5:
                long j3 = ec3Var.d;
                long l = l(ec3Var);
                long i = ec3Var.i();
                ec3Var.a(Math.max(6, ((mm4) this.c).c), false);
                long l2 = l(ec3Var);
                long i2 = ec3Var.i();
                if (l <= j && l2 > j) {
                    return new fk0(-9223372036854775807L, 0, i);
                }
                if (l2 <= j) {
                    return new fk0(l2, -2, i2);
                }
                return new fk0(l, -1, j3);
            default:
                long j4 = ec3Var.d;
                int min = (int) Math.min(112800L, ec3Var.c - j4);
                h48 h48Var = (h48) this.d;
                h48Var.K(min);
                ec3Var.f(h48Var.a, 0, min, false);
                int i3 = h48Var.c;
                long j5 = -1;
                long j6 = -1;
                long j7 = -9223372036854775807L;
                while (true) {
                    if (h48Var.a() >= 188) {
                        byte[] bArr = h48Var.a;
                        int i4 = h48Var.b;
                        while (true) {
                            if (i4 < i3) {
                                j2 = -9223372036854775807L;
                                if (bArr[i4] != 71) {
                                    i4++;
                                }
                            } else {
                                j2 = -9223372036854775807L;
                            }
                        }
                        int i5 = i4 + 188;
                        if (i5 <= i3) {
                            long a = tdi.a(h48Var, i4, this.b);
                            if (a != j2) {
                                long b = ((yze) this.c).b(a);
                                if (b > j) {
                                    if (j7 == j2) {
                                        return new fk0(b, -1, j4);
                                    }
                                    return new fk0(-9223372036854775807L, 0, j4 + j6);
                                }
                                j7 = b;
                                if (100000 + j7 > j) {
                                    return new fk0(-9223372036854775807L, 0, j4 + i4);
                                }
                                j6 = i4;
                            }
                            h48Var.N(i5);
                            j5 = i5;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                if (j7 != j2) {
                    return new fk0(j7, -2, j4 + j5);
                }
                return fk0.d;
        }
    }

    @Override
    public final void c() {
        switch (this.a) {
            case 5:
                return;
            default:
                byte[] bArr = pjf.b;
                ((h48) this.d).L(bArr.length, bArr);
                return;
        }
    }

    public final void d() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            dt3.a(drawable);
            k44 k44Var = (k44) this.d;
            if (k44Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = tq.b;
                ci9.n(drawable, k44Var, drawableState);
            }
        }
    }

    public final be9 e(boolean z) {
        yr5 yr5Var;
        yr5 yr5Var2;
        if (z && (yr5Var2 = (yr5) this.d) != null) {
            throw yr5Var2.a();
        }
        be9 j = be9.j(this.b, (Object[]) this.c, this);
        if (z && (yr5Var = (yr5) this.d) != null) {
            throw yr5Var.a();
        }
        return j;
    }

    @Override
    public final void f(Object obj) {
        by4 by4Var = (by4) obj;
        ml6 ml6Var = (ml6) this.c;
        if (by4Var instanceof as7) {
            ml6Var.a(0L, null, "EMPTY");
        } else if (by4Var instanceof yx4) {
            ml6Var.a(0L, null, "CANCELLED");
        } else if (by4Var instanceof cy4) {
            ml6Var.a(0L, null, "CANCELLED");
        } else if (by4Var != null) {
            ml6Var.a(0L, null, by4Var.getMessage());
        }
    }

    public zr5 g() {
        return e(false);
    }

    public final void i(zt2 zt2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            n37 n37Var = (n37) it.next();
            pjf.c0(n37Var.a, new a27(zt2Var, n37Var.b, (byte) 1));
        }
    }

    public final void j(int i, qq4 qq4Var, int i2, Object obj, long j) {
        i(new jk6(this, new ax6(1, i, qq4Var, i2, obj, pjf.n0(j), -9223372036854775807L), (byte) 11));
    }

    public final long l(ec3 ec3Var) {
        long j;
        boolean a;
        int d;
        long j2 = ec3Var.c;
        d31 d31Var = (d31) this.d;
        mm4 mm4Var = (mm4) this.c;
        while (true) {
            if (ec3Var.i() < j2 - 6) {
                int i = this.b;
                long i2 = ec3Var.i();
                h48 h48Var = new h48(17);
                ec3Var.f(h48Var.a, 0, 2, false);
                if (h48Var.g(0, ByteOrder.BIG_ENDIAN) != i) {
                    ec3Var.f = 0;
                    ec3Var.a((int) (i2 - ec3Var.d), false);
                    a = false;
                    j = 6;
                } else {
                    byte[] bArr = h48Var.a;
                    int i3 = 0;
                    j = 6;
                    while (i3 < 15 && (d = ec3Var.d(2 + i3, 15 - i3, bArr)) != -1) {
                        i3 += d;
                    }
                    h48Var.M(i3 + 2);
                    ec3Var.f = 0;
                    ec3Var.a((int) (i2 - ec3Var.d), false);
                    a = bxh.a(h48Var, mm4Var, i, d31Var);
                }
                if (a) {
                    break;
                }
                ec3Var.a(1, false);
            } else {
                j = 6;
                break;
            }
        }
        if (ec3Var.i() >= j2 - j) {
            ec3Var.a((int) (j2 - ec3Var.i()), false);
            return mm4Var.j;
        }
        return d31Var.a;
    }

    public final Object m(int i) {
        SparseArray sparseArray = (SparseArray) this.c;
        if (this.b == -1) {
            this.b = 0;
        }
        while (true) {
            int i2 = this.b;
            if (i2 <= 0 || i >= sparseArray.keyAt(i2)) {
                break;
            }
            this.b--;
        }
        while (this.b < sparseArray.size() - 1 && i >= sparseArray.keyAt(this.b + 1)) {
            this.b++;
        }
        return sparseArray.valueAt(this.b);
    }

    public final String n() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.b + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((Object[]) this.c)[i2];
            if (obj instanceof hca) {
                hca hcaVar = (hca) obj;
                boolean a = lv5.a(hcaVar.e(), pgb.c);
                int[] iArr = (int[]) this.d;
                if (a) {
                    if (iArr[i2] != -1) {
                        sb.append("[");
                        sb.append(((int[]) this.d)[i2]);
                        sb.append("]");
                    }
                } else {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(hcaVar.g(i3));
                    }
                }
            } else if (obj != ojh.c) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        return sb.toString();
    }

    @Override
    public final void onResult(Object obj) {
        final ml6 ml6Var = (ml6) this.c;
        int i = this.b;
        m23 m23Var = ((ey4) obj).a;
        ?? tLMethod = new TLMethod();
        tLMethod.credential = new TLObject();
        try {
            JSONObject jSONObject = new JSONObject(((Bundle) m23Var.a).getString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON"));
            tLMethod.credential.id = jSONObject.getString("id");
            tLMethod.credential.raw_id = jSONObject.getString("rawId");
            JSONObject jSONObject2 = jSONObject.getJSONObject("response");
            ?? tLObject = new TLObject();
            ?? tLObject2 = new TLObject();
            tLObject.client_data = tLObject2;
            tLObject2.data = new String(Base64.decode(jSONObject2.getString("clientDataJSON"), 8));
            tLObject.authenticator_data = Base64.decode(jSONObject2.getString("authenticatorData"), 8);
            tLObject.signature = Base64.decode(jSONObject2.getString("signature"), 8);
            String str = new String(Base64.decode(jSONObject2.getString("userHandle"), 8));
            tLObject.user_handle = str;
            int parseInt = Integer.parseInt(str.split(":")[0]);
            final long parseLong = Long.parseLong(tLObject.user_handle.split(":")[1]);
            tLMethod.credential.response = tLObject;
            bf bfVar = new bf(3, null, (Context) this.d);
            bfVar.r(500L);
            if (parseInt != ConnectionsManager.getInstance(i).getCurrentDatacenterId()) {
                int currentDatacenterId = ConnectionsManager.getInstance(i).getCurrentDatacenterId();
                long currentAuthKeyId = ConnectionsManager.getInstance(i).getCurrentAuthKeyId();
                ConnectionsManager.getInstance(i).setDefaultDatacenterId(parseInt);
                tLMethod.flags |= 1;
                tLMethod.from_dc_id = currentDatacenterId;
                tLMethod.from_auth_key_id = currentAuthKeyId;
            }
            final int sendRequestTyped = ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new mc((byte) 0), new ly4(bfVar, ml6Var, parseLong, (byte) 4), parseInt, 72);
            final int i2 = this.b;
            bfVar.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public final void onCancel(DialogInterface dialogInterface) {
                    ConnectionsManager.getInstance(i2).cancelRequest(sendRequestTyped, true);
                    ml6Var.a(Long.valueOf(parseLong), null, "CANCELLED");
                }
            });
        } catch (Exception e) {
            qe4.g(e, true);
            ml6Var.a(0L, null, e.getMessage());
        }
    }

    @Override
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        g27 g27Var = (g27) this.d;
        n17 n17Var = g27Var.j;
        l07 l07Var = (l07) this.c;
        int i = this.b;
        n17Var.getClass();
        n17 n17Var2 = g27Var.j;
        if (i == -1) {
            n17Var2.t();
            n17Var2.t.w0(list);
        } else {
            n17Var2.t();
            n17Var2.t.Z(i, list);
        }
        il8 il8Var = new il8();
        il8Var.a.c(20);
        il8Var.b();
        n17Var2.n(l07Var);
    }

    public final boolean p() {
        ColorStateList colorStateList;
        if (((Shader) this.c) == null && (colorStateList = (ColorStateList) this.d) != null && colorStateList.isStateful()) {
            return true;
        }
        return false;
    }

    public final void q(ud6 ud6Var, int i, int i2, qq4 qq4Var, int i3, Object obj, long j, long j2) {
        i(new m37(this, ud6Var, new ax6(i, i2, qq4Var, i3, obj, pjf.n0(j), pjf.n0(j2)), (byte) 1));
    }

    public final void r(ud6 ud6Var, int i) {
        s(ud6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void s(ud6 ud6Var, int i, int i2, qq4 qq4Var, int i3, Object obj, long j, long j2) {
        i(new m37(this, ud6Var, new ax6(i, i2, qq4Var, i3, obj, pjf.n0(j), pjf.n0(j2)), (byte) 0));
    }

    public final void t(ud6 ud6Var, int i, int i2, qq4 qq4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        i(new lh(this, ud6Var, new ax6(i, i2, qq4Var, i3, obj, pjf.n0(j), pjf.n0(j2)), iOException, z));
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                return n();
            default:
                return super.toString();
        }
    }

    public final void u(ud6 ud6Var, int i, IOException iOException, boolean z) {
        t(ud6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public final void v(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.c;
        Context context = imageView.getContext();
        int[] iArr = v69.f;
        c27 I = c27.I(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) I.c;
        fqf.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) I.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = h1h.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                dt3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(I.A(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(dt3.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            I.N();
        }
    }

    public final void w(ud6 ud6Var, int i, int i2, qq4 qq4Var, int i3, Object obj, long j, long j2, int i4) {
        i(new po(this, ud6Var, new ax6(i, i2, qq4Var, i3, obj, pjf.n0(j), pjf.n0(j2)), i4, (byte) 5));
    }

    public yq y(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, qr5.b(objArr.length, i));
        }
        knh.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public yq z(Set set) {
        if (qp8.B(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, qr5.b(objArr.length, size));
            }
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            y(entry.getKey(), entry.getValue());
        }
        return this;
    }

    private final void x() {
    }

    @Override
    public final void F() {
    }

    @Override
    public final void o(Throwable th) {
    }

    public yq(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 23;
        this.b = i;
        this.d = str;
        this.c = arrayList;
    }

    public yq(rb9 rb9Var, byte b) {
        this.a = b;
        this.d = rb9Var;
    }

    public yq(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    public yq(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public yq(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public yq(gp9 gp9Var) {
        this.a = (byte) 16;
        this.c = new SparseArray();
        this.d = gp9Var;
        this.b = -1;
    }

    public yq(mm4 mm4Var, int i) {
        this.a = (byte) 5;
        this.c = mm4Var;
        this.b = i;
        this.d = new Object();
    }

    public yq(int i, yze yzeVar) {
        this.a = (byte) 19;
        this.b = i;
        this.c = yzeVar;
        this.d = new h48();
    }

    public yq(int i, iab iabVar, oh2 oh2Var) {
        this.a = (byte) 17;
        this.b = i;
        this.c = iabVar;
        this.d = oh2Var;
    }

    public yq(byte b, boolean z) {
        this.a = b;
    }

    public yq(byte b) {
        this.a = b;
        switch (b) {
            case 22:
                this.c = new Object[8];
                this.b = 0;
                return;
            default:
                int i = zl0.y;
                this.c = new or5[i];
                this.d = new Bitmap[i];
                return;
        }
    }

    public yq(qq4 qq4Var, int i, String str) {
        this.a = (byte) 8;
        this.c = qq4Var;
        this.b = i;
        this.d = str;
    }

    public yq(g27 g27Var, l07 l07Var, int i) {
        this.a = (byte) 9;
        this.d = g27Var;
        this.c = l07Var;
        this.b = i;
    }
}
