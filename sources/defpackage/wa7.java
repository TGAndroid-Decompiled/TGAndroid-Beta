package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.DesugarCollections;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.io.StringReader;
import java.lang.reflect.Array;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
import org.xmlpull.v1.XmlPullParserException;
public final class wa7 implements wi7, o6a, acf, dg8, rj9, zx9, m59, l59, sd5, wd5, ufb, nmb {
    public static wa7 e;
    public final byte a;
    public Object b;
    public Object c;
    public Object d;

    public wa7(sm4 sm4Var, l9f l9fVar, um7 um7Var, boolean z) {
        en7 en7Var;
        int i;
        boolean z2;
        byte b;
        int i2 = 2;
        this.a = (byte) 2;
        this.d = sm4Var;
        this.c = new ArrayList();
        um7 um7Var2 = um7Var;
        byte b2 = 0;
        int i3 = 0;
        while (true) {
            en7Var = en7.ECI;
            if (um7Var2 == null) {
                break;
            }
            int i4 = um7Var2.c;
            int i5 = b2 + um7Var2.d;
            um7 um7Var3 = um7Var2.e;
            int i6 = i3;
            en7 en7Var2 = um7Var2.a;
            if ((en7Var2 == en7.BYTE && um7Var3 == null && i4 != 0) || (um7Var3 != null && i4 != um7Var3.c)) {
                z2 = true;
            } else {
                z2 = false;
            }
            i = z2 ? 1 : i6;
            if (um7Var3 != null && um7Var3.a == en7Var2 && !z2) {
                b = i5;
            } else {
                ((ArrayList) this.c).add(0, new vm7(this, en7Var2, um7Var2.b, i4, i5));
                b = 0;
            }
            if (z2) {
                ((ArrayList) this.c).add(0, new vm7(this, en7Var, um7Var2.b, um7Var2.c, 0));
            }
            i3 = i;
            um7Var2 = um7Var3;
            b2 = b;
        }
        int i7 = i3;
        boolean z3 = sm4Var.b;
        x74 x74Var = (x74) sm4Var.e;
        if (z3) {
            vm7 vm7Var = (vm7) ((ArrayList) this.c).get(0);
            if (vm7Var != null && vm7Var.a != en7Var && i7 != 0) {
                ((ArrayList) this.c).add(0, new vm7(this, en7Var, 0, 0, 0));
            }
            ((ArrayList) this.c).add(((vm7) ((ArrayList) this.c).get(0)).a == en7Var ? 1 : 0, new vm7(this, en7.FNC1_FIRST_POSITION, 0, 0, 0));
        }
        if (z) {
            this.b = l9fVar;
            return;
        }
        int i8 = l9fVar.a;
        int i9 = 26;
        if (i8 <= 9) {
            i2 = 1;
        } else if (i8 > 26) {
            i2 = 3;
        }
        int F = vs8.F(i2);
        if (F != 0) {
            if (F != 1) {
                i = 27;
                i9 = 40;
            } else {
                i = 10;
            }
        } else {
            i9 = 9;
        }
        int C = C(l9fVar);
        while (i8 < i9 && !q64.d(C, l9f.c(i8), x74Var)) {
            i8++;
        }
        while (i8 > i && q64.d(C, l9f.c(i8 - 1), x74Var)) {
            i8--;
        }
        this.b = l9f.c(i8);
    }

    public static int H(xa7 xa7Var, ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            xa7 xa7Var2 = (xa7) arrayList.get(i);
            if (xa7Var2 == xa7Var || (xa7Var2.j1() == xa7Var.j1() && xa7.E0(xa7Var2.k) == xa7.E0(xa7Var.k))) {
                return i;
            }
        }
        return -1;
    }

    public static boolean J() {
        if (!Log.isLoggable("FirebaseMessaging", 3)) {
            if (Build.VERSION.SDK_INT != 23 || !Log.isLoggable("FirebaseMessaging", 3)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static wa7 L(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new wa7(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public static StringBuilder M(String str) {
        StringBuilder sb;
        String[] strArr;
        byte b;
        byte[] I;
        byte b2;
        try {
            BufferedReader bufferedReader = new BufferedReader(new StringReader(str));
            byte b3 = 0;
            boolean z = false;
            wa7 wa7Var = null;
            String str2 = null;
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else if (!readLine.startsWith("PHOTO")) {
                    if (readLine.indexOf(58) >= 0) {
                        if (readLine.startsWith("BEGIN:VCARD")) {
                            wa7Var = new wa7(b3);
                            wa7Var.c = new ArrayList();
                            wa7Var.d = new ArrayList();
                        } else if (readLine.startsWith("END:VCARD") && wa7Var != null) {
                            z = true;
                        }
                    }
                    if (str2 != null) {
                        readLine = str2 + readLine;
                        str2 = null;
                    }
                    if (readLine.contains("=QUOTED-PRINTABLE") && readLine.endsWith("=")) {
                        str2 = readLine.substring(b3, readLine.length() - 1);
                    } else {
                        int indexOf = readLine.indexOf(":");
                        if (indexOf >= 0) {
                            strArr = new String[]{readLine.substring(b3, indexOf), readLine.substring(indexOf + 1).trim()};
                        } else {
                            strArr = new String[]{readLine.trim()};
                        }
                        if (strArr.length >= 2 && wa7Var != null) {
                            if (strArr[b3].startsWith("ORG")) {
                                String[] split = strArr[b3].split(";");
                                int length = split.length;
                                int i = b3;
                                String str3 = null;
                                String str4 = null;
                                while (i < length) {
                                    String[] split2 = split[i].split("=");
                                    sb = null;
                                    try {
                                        if (split2.length != 2) {
                                            b2 = b3;
                                        } else {
                                            b2 = b3;
                                            if (split2[b3].equals("CHARSET")) {
                                                str4 = split2[1];
                                            } else if (split2[b2].equals("ENCODING")) {
                                                str3 = split2[1];
                                            }
                                        }
                                        i++;
                                        b3 = b2;
                                    } catch (Throwable unused) {
                                        return sb;
                                    }
                                }
                                b = b3;
                                wa7Var.b = strArr[1];
                                if (str3 != null && str3.equalsIgnoreCase("QUOTED-PRINTABLE") && (I = nm.I(nm.k1((String) wa7Var.b))) != null && I.length != 0) {
                                    wa7Var.b = new String(I, str4);
                                }
                                wa7Var.b = ((String) wa7Var.b).replace(';', ' ');
                            } else {
                                b = b3;
                                if (strArr[b].startsWith("TEL")) {
                                    if (strArr[1].length() > 0) {
                                        ((ArrayList) wa7Var.d).add(strArr[1]);
                                    }
                                } else if (strArr[b].startsWith("EMAIL")) {
                                    String str5 = strArr[1];
                                    if (str5.length() > 0) {
                                        ((ArrayList) wa7Var.c).add(str5);
                                    }
                                }
                            }
                        } else {
                            b = b3;
                        }
                        b3 = b;
                    }
                }
                return sb;
            }
            byte b4 = b3;
            sb = null;
            try {
                bufferedReader.close();
            } catch (Exception e2) {
                tg4.g(e2, true);
            }
            if (!z) {
                return null;
            }
            StringBuilder sb2 = new StringBuilder();
            for (int i2 = b4; i2 < ((ArrayList) wa7Var.d).size(); i2++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                String str6 = (String) ((ArrayList) wa7Var.d).get(i2);
                if (!str6.contains("#") && !str6.contains("*")) {
                    sb2.append(sf8.g().f(str6));
                } else {
                    sb2.append(str6);
                }
            }
            for (int i3 = b4; i3 < ((ArrayList) wa7Var.c).size(); i3++) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append(sf8.g().f((String) ((ArrayList) wa7Var.c).get(i3)));
            }
            if (!TextUtils.isEmpty((String) wa7Var.b)) {
                if (sb2.length() > 0) {
                    sb2.append('\n');
                }
                sb2.append((String) wa7Var.b);
            }
            return sb2;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static void U(Context context, d8f d8fVar, Runnable runnable) {
        wa7 wa7Var = new wa7((byte) 28);
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
        String M0 = ki6.M0(2131743644, null);
        ze zeVar = alertDialog$Builder.a;
        zeVar.V = M0;
        LinearLayout j = g59.j(context, 1);
        TextView textView = new TextView(context);
        textView.setLetterSpacing(0.025f);
        cke.X(textView, aje.d5, null);
        textView.setTextSize(1, 14.0f);
        j.addView(textView, nqh.t(-1, -2, 0, 24, 0, 24, 0));
        ni2 ni2Var = new ni2(1, null, context);
        wa7Var.b = ni2Var;
        ni2Var.getTextView().getLayoutParams().width = -1;
        ((ni2) wa7Var.b).getTextView().setTextSize(1, 14.0f);
        j.addView((ni2) wa7Var.b, nqh.t(-1, 48, 3, 8, 0, 8, 0));
        boolean[] zArr = new boolean[1];
        textView.setText(nm.X2(ki6.M0(2131752862, null)));
        ((ni2) wa7Var.b).e(nm.S2(ki6.M0(2131752863, null), -1, 0, new qh1(context, (byte) 28), null), "", false, false, false);
        alertDialog$Builder.n(j);
        alertDialog$Builder.j(ki6.M0(2131751694, null), new ej((byte) 1, d8fVar, zArr));
        alertDialog$Builder.g(ki6.M0(2131752532, null), new wte((byte) 28));
        wa7Var.c = zeVar;
        zeVar.show();
        TextView textView2 = (TextView) ((ze) wa7Var.c).d(-1);
        wa7Var.d = textView2;
        textView2.setEnabled(false);
        ((TextView) wa7Var.d).setAlpha(0.5f);
        ((ni2) wa7Var.b).setOnClickListener(new kye(wa7Var, (byte) 9));
        ((ni2) wa7Var.b).setBackground(aje.d0(aje.v0(null, aje.c6, false), 7, -1));
        ((ze) wa7Var.c).setOnDismissListener(new nh(zArr, runnable));
    }

    public static wa7 b(View view) {
        return new wa7(view);
    }

    public static Object s(Task task) {
        try {
            return Tasks.await(task, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException e2) {
            e = e2;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e3) {
            Throwable cause = e3.getCause();
            if (!(cause instanceof IOException)) {
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                }
                throw new IOException(e3);
            }
            throw ((IOException) cause);
        } catch (TimeoutException e4) {
            e = e4;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        }
    }

    public static Object[] v(Object[] objArr, int[] iArr) {
        int length = objArr.length;
        Class<?> componentType = objArr.getClass().getComponentType();
        tde tdeVar = gee.a0;
        int i = -1;
        for (int i2 : iArr) {
            i = Math.max(i, i2);
        }
        Object[] objArr2 = (Object[]) Array.newInstance(componentType, i + 1);
        for (int i3 = 0; i3 < length; i3++) {
            objArr2[iArr[i3]] = objArr[i3];
        }
        return objArr2;
    }

    public static wa7 w(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        wa7 wa7Var = new wa7(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) wa7Var.c)) {
            ((ArrayDeque) wa7Var.c).clear();
            String string = ((SharedPreferences) wa7Var.b).getString("topic_operation_queue", "");
            if (!TextUtils.isEmpty(string) && string.contains(",")) {
                String[] split = string.split(",", -1);
                if (split.length == 0) {
                    Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                }
                for (String str : split) {
                    if (!TextUtils.isEmpty(str)) {
                        ((ArrayDeque) wa7Var.c).add(str);
                    }
                }
                return wa7Var;
            }
            return wa7Var;
        }
    }

    public final Drawable A(int i) {
        int resourceId;
        Drawable f;
        if (((TypedArray) this.c).hasValue(i) && (resourceId = ((TypedArray) this.c).getResourceId(i, 0)) != 0) {
            rq a = rq.a();
            Context context = (Context) this.b;
            synchronized (a) {
                f = a.a.f(resourceId, context, true);
            }
            return f;
        }
        return null;
    }

    public final Typeface B(int i, int i2, ur urVar) {
        ur urVar2;
        XmlPullParserException xmlPullParserException;
        IOException iOException;
        int resourceId = ((TypedArray) this.c).getResourceId(i, 0);
        if (resourceId != 0) {
            TypedValue typedValue = (TypedValue) this.d;
            if (typedValue == null) {
                typedValue = new TypedValue();
                this.d = typedValue;
            }
            Context context = (Context) this.b;
            ThreadLocal threadLocal = zl9.a;
            if (!context.isRestricted()) {
                Resources resources = context.getResources();
                resources.getValue(resourceId, typedValue, true);
                CharSequence charSequence = typedValue.string;
                if (charSequence != null) {
                    String charSequence2 = charSequence.toString();
                    if (!charSequence2.startsWith("res/")) {
                        urVar.f();
                        return null;
                    }
                    int i3 = typedValue.assetCookie;
                    hp6 hp6Var = t2f.b;
                    Typeface typeface = (Typeface) hp6Var.a(t2f.b(resources, resourceId, charSequence2, i3, i2));
                    if (typeface != null) {
                        new Handler(Looper.getMainLooper()).post(new e89(urVar, typeface, (byte) 23));
                        return typeface;
                    }
                    try {
                        if (charSequence2.toLowerCase().endsWith(".xml")) {
                            us4 a = tlh.a(resources.getXml(resourceId), resources);
                            if (a == null) {
                                try {
                                    Log.e("ResourcesCompat", "Failed to find font-family tag");
                                    urVar.f();
                                    return null;
                                } catch (IOException e2) {
                                    iOException = e2;
                                    urVar2 = urVar;
                                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                                    urVar2.f();
                                    return null;
                                } catch (XmlPullParserException e3) {
                                    xmlPullParserException = e3;
                                    urVar2 = urVar;
                                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                                    urVar2.f();
                                    return null;
                                }
                            }
                            try {
                                return t2f.a(context, a, resources, resourceId, charSequence2, typedValue.assetCookie, i2, urVar);
                            } catch (IOException e4) {
                                e = e4;
                                urVar2 = urVar;
                                iOException = e;
                                Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                                urVar2.f();
                                return null;
                            } catch (XmlPullParserException e5) {
                                e = e5;
                                urVar2 = urVar;
                                xmlPullParserException = e;
                                Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                                urVar2.f();
                                return null;
                            }
                        }
                        urVar2 = urVar;
                        try {
                            int i4 = typedValue.assetCookie;
                            Typeface d = t2f.a.d(context, resources, resourceId, charSequence2, i2);
                            if (d != null) {
                                hp6Var.b(t2f.b(resources, resourceId, charSequence2, i4, i2), d);
                                new Handler(Looper.getMainLooper()).post(new e89(urVar2, d, (byte) 23));
                            } else {
                                urVar2.f();
                            }
                            return d;
                        } catch (IOException e6) {
                            e = e6;
                            iOException = e;
                            Log.e("ResourcesCompat", "Failed to read xml resource ".concat(charSequence2), iOException);
                            urVar2.f();
                            return null;
                        } catch (XmlPullParserException e7) {
                            e = e7;
                            xmlPullParserException = e;
                            Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(charSequence2), xmlPullParserException);
                            urVar2.f();
                            return null;
                        }
                    } catch (IOException e8) {
                        e = e8;
                        urVar2 = urVar;
                    } catch (XmlPullParserException e9) {
                        e = e9;
                        urVar2 = urVar;
                    }
                } else {
                    String resourceName = resources.getResourceName(resourceId);
                    String hexString = Integer.toHexString(resourceId);
                    throw new Resources.NotFoundException("Resource \"" + resourceName + "\" (" + hexString + ") is not a Font: " + typedValue);
                }
            }
        }
        return null;
    }

    public final int C(l9f l9fVar) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            vm7 vm7Var = (vm7) obj;
            int i3 = vm7Var.d;
            en7 en7Var = vm7Var.a;
            int a = en7Var.a(l9fVar);
            int i4 = a + 4;
            int ordinal = en7Var.ordinal();
            int i5 = 4;
            if (ordinal != 1) {
                int i6 = 6;
                if (ordinal != 2) {
                    if (ordinal != 4) {
                        if (ordinal != 5) {
                            if (ordinal == 6) {
                                i4 += i3 * 13;
                            }
                        } else {
                            i4 = a + 12;
                        }
                    } else {
                        i4 += vm7Var.a() << 3;
                    }
                } else {
                    int i7 = ((i3 / 2) * 11) + i4;
                    if (i3 % 2 != 1) {
                        i6 = 0;
                    }
                    i4 = i7 + i6;
                }
            } else {
                int i8 = ((i3 / 3) * 10) + i4;
                int i9 = i3 % 3;
                if (i9 != 1) {
                    if (i9 == 2) {
                        i5 = 7;
                    } else {
                        i5 = 0;
                    }
                }
                i4 = i8 + i5;
            }
            i += i4;
        }
        return i;
    }

    public final kef D(ek2 ek2Var, String str) {
        boolean isInstance;
        kef q1;
        oef oefVar = (oef) this.c;
        qef qefVar = (qef) this.b;
        qefVar.getClass();
        LinkedHashMap linkedHashMap = qefVar.a;
        kef kefVar = (kef) linkedHashMap.get(str);
        Class cls = ek2Var.a;
        cls.getClass();
        Map map = ek2.b;
        map.getClass();
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            isInstance = s2f.c(num.intValue(), kefVar);
        } else {
            if (cls.isPrimitive()) {
                cls = yph.a(xg9.a(cls));
            }
            isInstance = cls.isInstance(kefVar);
        }
        if (isInstance) {
            if (oefVar instanceof b2a) {
                b2a b2aVar = (b2a) oefVar;
                kefVar.getClass();
                v96 v96Var = b2aVar.d;
                if (v96Var != null) {
                    aq aqVar = b2aVar.e;
                    aqVar.getClass();
                    qqh.a(kefVar, aqVar, v96Var);
                }
            }
            kefVar.getClass();
            return kefVar;
        }
        fq7 fq7Var = new fq7((z33) this.d);
        ((LinkedHashMap) fq7Var.a).put(q7i.e, str);
        try {
            q1 = oefVar.q1(ek2Var, fq7Var);
        } catch (Error unused) {
            q1 = oefVar.q1(ek2Var, x33.b);
        }
        q1.getClass();
        kef kefVar2 = (kef) linkedHashMap.put(str, q1);
        if (kefVar2 != null) {
            kefVar2.a();
        }
        return q1;
    }

    @Override
    public final void E0(int i, boolean z) {
        uqa uqaVar = (uqa) this.d;
        ooa ooaVar = (ooa) this.b;
        if (z) {
            boolean n0 = uqa.n0(ooaVar.y);
            uqaVar.f1[n0 ? 1 : 0] = i;
            if (!n0) {
                fna.C(i);
            } else if (uqaVar.Y(ooaVar.y) >= 5 || uqa.A0(ooaVar.y)) {
                fna.G(i);
            }
        }
        ooaVar.h.K1();
        nm.a4(ooaVar.h);
        ooaVar.g();
        uqaVar.I1(ooaVar, true);
        ooaVar.h.invalidate();
        c65 c65Var = uqaVar.W1;
        if (c65Var != null) {
            c65Var.g();
        }
    }

    @Override
    public final void F() {
        ((ooa) this.b).h.K1();
        uqa uqaVar = (uqa) this.d;
        uqaVar.C();
        c65 c65Var = uqaVar.W1;
        if (c65Var != null) {
            c65Var.g();
        }
    }

    @Override
    public final long G(int i) {
        boolean z;
        long[] jArr = (long[]) this.d;
        boolean z2 = false;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        evh.f(z);
        if (i < jArr.length) {
            z2 = true;
        }
        evh.f(z2);
        return jArr[i];
    }

    @Override
    public final void I(float f, float f2, int i, int i2) {
        ooa ooaVar = (ooa) this.b;
        ooaVar.s.x1(i);
        uqa.L1(ooaVar, ooaVar.h.getWidth());
        ooaVar.h.e0();
        if (i2 >= 0) {
            f = f2;
        } else {
            i2 = 0;
        }
        ooaVar.s.g1(i2, Math.round(f) - ooaVar.h.getPaddingTop());
    }

    @Override
    public final boolean K(float f) {
        int i;
        int i2;
        ooa ooaVar = (ooa) this.b;
        uqa uqaVar = (uqa) this.d;
        if (ooaVar != uqaVar.b0[0] || !uqa.s0(ooaVar) || ((i = ooaVar.y) != 0 && !uqa.n0(i))) {
            return false;
        }
        if ((!uqaVar.d1 || !uqa.n0(ooaVar.y)) && !uqaVar.Z0 && !uqaVar.r0() && !uqaVar.u0() && !ooaVar.h.getFastScroll().n && f >= ooaVar.h.getPaddingTop() - uqa.f0(ooaVar.s.J)) {
            of9 adapter = ooaVar.h.getAdapter();
            if (adapter == null || ((i2 = adapter.b()) == 1 && adapter.d(0) == 2)) {
                i2 = 0;
            }
            if (i2 > 0 && !PhotoViewer.s0().W0()) {
                return true;
            }
        }
        return false;
    }

    public final String N() {
        String str;
        synchronized (((ArrayDeque) this.c)) {
            str = (String) ((ArrayDeque) this.c).peek();
        }
        return str;
    }

    public final void O(String str, String str2, String str3, String str4) {
        dn4 dn4Var = (dn4) this.c;
        if (str2 != null && str3 != null) {
            dn4Var.a();
            sn4 sn4Var = dn4Var.c;
            String str5 = sn4Var.h;
            dn4Var.a();
            String str6 = sn4Var.a;
            if (str5 != null) {
                URL url = new URL(ss6.q(str, ":", str4, emb.n("https://fcmregistrations.googleapis.com/v1/projects/", str5, "/registrations/", str3, "/topicSubscriptions/")));
                if (J()) {
                    StringBuilder n = emb.n("Topic ", str4, " for: ", str, " with url: ");
                    n.append(url);
                    Log.d("FirebaseMessaging", n.toString());
                }
                HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("x-goog-api-key", str6);
                httpURLConnection.setRequestProperty("x-goog-firebase-installations-auth", str2);
                httpURLConnection.setDoOutput(false);
                try {
                    try {
                        int responseCode = httpURLConnection.getResponseCode();
                        String responseMessage = httpURLConnection.getResponseMessage();
                        try {
                            InputStream inputStream = httpURLConnection.getInputStream();
                            if (inputStream != null) {
                                inputStream.close();
                            }
                        } catch (IOException unused) {
                        }
                        try {
                            InputStream errorStream = httpURLConnection.getErrorStream();
                            if (errorStream != null) {
                                errorStream.close();
                            }
                        } catch (IOException unused2) {
                        }
                        httpURLConnection.disconnect();
                        if (responseCode >= 200 && responseCode < 300) {
                            if (J()) {
                                Log.d("FirebaseMessaging", h50.j("Topic ", str4, " for: ", str, " succeeded."));
                                return;
                            }
                            return;
                        } else if (responseCode != 404 && responseCode != 403) {
                            if (responseCode >= 500) {
                                as3.d("INTERNAL_SERVER_ERROR");
                                return;
                            }
                            throw new IOException("Topic " + str4 + " failed with status: " + responseCode);
                        } else {
                            if (J()) {
                                Log.d("FirebaseMessaging", "Topic " + str4 + " failed: " + responseMessage);
                            }
                            as3.d(ss6.p("Topic ", str4, " failed: ", responseMessage));
                            return;
                        }
                    } catch (IOException e2) {
                        throw new IOException("SERVICE_NOT_AVAILABLE", e2);
                    }
                } catch (Throwable th) {
                    try {
                        InputStream inputStream2 = httpURLConnection.getInputStream();
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                    } catch (IOException unused3) {
                    }
                    try {
                        InputStream errorStream2 = httpURLConnection.getErrorStream();
                        if (errorStream2 != null) {
                            errorStream2.close();
                        }
                    } catch (IOException unused4) {
                    }
                    httpURLConnection.disconnect();
                    throw th;
                }
            }
            as3.d("Project ID or API Key is missing");
            return;
        }
        as3.d("FIS auth token or FIS ID is empty");
    }

    public final void P(lm9 lm9Var, Serializable serializable) {
        EnumMap enumMap = (EnumMap) this.d;
        if (enumMap == null) {
            enumMap = new EnumMap(lm9.class);
            this.d = enumMap;
        }
        enumMap.put((EnumMap) lm9Var, (lm9) serializable);
    }

    public final void Q() {
        ((TypedArray) this.c).recycle();
    }

    public final boolean R(Object obj) {
        boolean remove;
        synchronized (((ArrayDeque) this.c)) {
            remove = ((ArrayDeque) this.c).remove(obj);
            if (remove) {
                ((ScheduledThreadPoolExecutor) this.d).execute(new i7a(this, (byte) 26));
            }
        }
        return remove;
    }

    @Override
    public final List S(long j) {
        List list = (List) this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            long[] jArr = (long[]) this.c;
            int i2 = i << 1;
            if (jArr[i2] <= j && j < jArr[i2 + 1]) {
                fxf fxfVar = (fxf) list.get(i);
                j63 j63Var = fxfVar.a;
                if (j63Var.e == -3.4028235E38f) {
                    arrayList2.add(fxfVar);
                } else {
                    arrayList.add(j63Var);
                }
            }
        }
        Collections.sort(arrayList2, new v5a((byte) 27));
        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
            j63 j63Var2 = ((fxf) arrayList2.get(i3)).a;
            arrayList.add(new j63(j63Var2.a, j63Var2.b, j63Var2.c, j63Var2.d, (-1) - i3, 1, j63Var2.g, j63Var2.h, j63Var2.i, j63Var2.n, j63Var2.o, j63Var2.j, j63Var2.k, j63Var2.l, j63Var2.m, j63Var2.p, j63Var2.q, j63Var2.r));
        }
        return arrayList;
    }

    @Override
    public final void T() {
        uqa uqaVar = (uqa) this.d;
        ooa ooaVar = (ooa) this.b;
        uqaVar.I1(ooaVar, true);
        int i = spa.T;
        ooaVar.g();
        ooaVar.h.invalidate();
        c65 c65Var = uqaVar.W1;
        if (c65Var != null) {
            c65Var.g();
        }
    }

    @Override
    public final void X() {
        ((ooa) this.b).h.P0(true);
    }

    @Override
    public final void a() {
        ((lr1) this.b).c(false);
        ((e) this.c).presentFragment(new yv1((Bundle) this.d));
    }

    @Override
    public final void c() {
        d8f d8fVar;
        boolean[] zArr = (boolean[]) this.b;
        if (!zArr[0] && (d8fVar = (d8f) this.c) != null) {
            zArr[0] = true;
            d8fVar.a(Boolean.TRUE);
        }
        nm.i3(new h((u41) this.d, (byte) 1), 200L);
    }

    @Override
    public final int d(View view) {
        if ((view instanceof xqa) && (view.getLayoutParams() instanceof wf9)) {
            ((ooa) this.b).h.getClass();
            int U = RecyclerView.U(view);
            if (U != -1) {
                return U;
            }
            return Integer.MIN_VALUE;
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final int d0(Object obj) {
        wdb wdbVar;
        kqa[] kqaVarArr = ((uqa) this.d).i1;
        of9 adapter = ((ooa) this.b).h.getAdapter();
        if (adapter instanceof sqa) {
            sqa sqaVar = (sqa) adapter;
            ArrayList arrayList = sqaVar.r;
            int indexOf = arrayList.indexOf(obj);
            if (indexOf >= 0) {
                return indexOf;
            }
            if ((obj instanceof xa7) && (wdbVar = sqaVar.s) != null) {
                int H = H((xa7) obj, wdbVar.i);
                if (H >= 0) {
                    return arrayList.size() + H;
                }
                return Integer.MIN_VALUE;
            }
            return Integer.MIN_VALUE;
        } else if (obj instanceof xa7) {
            int H2 = H((xa7) obj, kqaVarArr[0].a);
            if (H2 >= 0) {
                return kqaVarArr[0].m + H2;
            }
            return Integer.MIN_VALUE;
        } else {
            return Integer.MIN_VALUE;
        }
    }

    @Override
    public final void e(z68 z68Var) {
        long d;
        long j;
        ((aoe) this.c).getClass();
        String str = t7f.a;
        aoe aoeVar = (aoe) this.c;
        synchronized (aoeVar) {
            long j2 = aoeVar.c;
            if (j2 != -9223372036854775807L) {
                d = j2 + aoeVar.b;
            } else {
                d = aoeVar.d();
            }
            j = d;
        }
        long e2 = ((aoe) this.c).e();
        if (j != -9223372036854775807L && e2 != -9223372036854775807L) {
            dt4 dt4Var = (dt4) this.b;
            if (e2 != dt4Var.y) {
                ct4 a = dt4Var.a();
                a.x = e2;
                dt4 dt4Var2 = new dt4(a);
                this.b = dt4Var2;
                ((axe) this.d).g(dt4Var2);
            }
            int a2 = z68Var.a();
            ((axe) this.d).e(a2, z68Var);
            ((axe) this.d).a(j, 1, a2, 0, null);
        }
    }

    @Override
    public final void f(aoe aoeVar, yb4 yb4Var, o1f o1fVar) {
        this.c = aoeVar;
        o1fVar.a();
        o1fVar.b();
        axe X0 = yb4Var.X0(o1fVar.d, 5);
        this.d = X0;
        X0.g((dt4) this.b);
    }

    @Override
    public final int g(long j) {
        long[] jArr = (long[]) this.d;
        int b = t7f.b(jArr, j, false);
        if (b < jArr.length) {
            return b;
        }
        return -1;
    }

    @Override
    public final int g0() {
        return nm.M(18.0f);
    }

    @Override
    public final Object mo6get() {
        switch (this.a) {
            case 13:
                return new bl2((Context) ((t9) this.b).a, (h0a) ((m59) this.c).mo6get(), (nc0) ((egi) this.d).mo6get(), (byte) 22);
            case 14:
                return new dka((hz2) ((yd3) this.b).b, (tme) ((l59) this.c).mo6get(), (o93) ((l59) this.d).mo6get());
            default:
                return new p0f(new Object(), new egi((byte) 29), (kf3) ((un2) this.b).mo6get(), (dc0) ((ts2) this.c).mo6get(), (ewf) ((fha) this.d).mo6get());
        }
    }

    @Override
    public final boolean i() {
        return !((uqa) this.d).a;
    }

    @Override
    public final int l() {
        return 0;
    }

    @Override
    public final void m(ArrayList arrayList) {
        String str;
        if (!arrayList.isEmpty()) {
            str = ((ufa) arrayList.get(0)).c;
        } else {
            str = null;
        }
        if (str == null) {
            return;
        }
        Utilities.e.b(new xx8(str, (e8f) this.b, (e) this.c, (d8f) this.d));
    }

    @Override
    public final void n(ArrayList arrayList) {
        ecf ecfVar = (ecf) this.d;
        if (ecfVar.b == ((zfb) this.c)) {
            ecfVar.g = arrayList;
        }
    }

    @Override
    public final int n0() {
        return ((long[]) this.d).length;
    }

    @Override
    public final void o(long j, long j2, boolean z) {
        ((wd1) this.b).h(j, j2, z);
    }

    @Override
    public final void onError(ccf ccfVar, Exception exc) {
        gib gibVar = ((av8) this.d).R;
        if (gibVar != null) {
            gibVar.run();
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        kgb kgbVar = (kgb) this.b;
        Runnable[] runnableArr = (Runnable[]) this.c;
        av8 av8Var = (av8) this.d;
        p20 p20Var = av8Var.L;
        if (p20Var != null && p20Var.g) {
            int i = av8Var.f;
            int i2 = av8Var.h;
            p20Var.d = true;
            p20Var.e = i;
            p20Var.f = i2;
            iz4 iz4Var = (iz4) p20Var.c;
            if (iz4Var != null) {
                iz4Var.a(Integer.valueOf(i), Integer.valueOf(p20Var.f));
            }
        }
        Runnable runnable = runnableArr[0];
        if (runnable != null) {
            av8Var.post(runnable);
            runnableArr[0] = null;
            Bitmap bitmap = av8Var.a;
            if (bitmap != null) {
                bitmap.recycle();
                if (kgbVar.M0 == av8Var.a) {
                    kgbVar.M0 = null;
                }
                av8Var.a = null;
                av8Var.invalidate();
                return;
            }
            return;
        }
        z9f z9fVar = av8Var.n;
        if (z9fVar != null) {
            if (p20Var == null || !p20Var.g) {
                z9fVar.animate().alpha(1.0f).setDuration(180L).withEndAction(new nd8(this, kgbVar, (byte) 24)).start();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        av8 av8Var = (av8) this.d;
        ccf ccfVar = av8Var.e;
        if (ccfVar == null) {
            return;
        }
        boolean c0 = ccfVar.c0();
        zu8 zu8Var = av8Var.O;
        if (c0) {
            nm.h3(zu8Var);
        } else {
            nm.r(zu8Var);
        }
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        ((av8) this.d).h();
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        av8 av8Var = (av8) this.d;
        kgb kgbVar = (kgb) this.b;
        if (kgbVar != null) {
            jgb V = av8Var.e.V(kgbVar.d1);
            kgbVar.d1 = V;
            z9f z9fVar = av8Var.n;
            if (z9fVar != null) {
                z9fVar.setHDRInfo(V);
            }
        }
        int i4 = (int) (i * f);
        av8Var.f = i4;
        int i5 = (int) (i2 * f);
        av8Var.h = i5;
        if (kgbVar != null && (kgbVar.k0 != i4 || kgbVar.l0 != i5)) {
            kgbVar.k0 = i4;
            kgbVar.l0 = i5;
            kgbVar.z();
        }
        av8Var.a();
        z9f z9fVar2 = av8Var.n;
        if (z9fVar2 != null) {
            int i6 = av8Var.f;
            int i7 = av8Var.h;
            z9fVar2.d = i6;
            z9fVar2.e = i7;
            lk4 lk4Var = z9fVar2.b;
            if (lk4Var != null) {
                lk4Var.postRunnable(new ik4(lk4Var, i6, i7, (byte) 0));
            }
        }
    }

    @Override
    public final void p(boolean z) {
        ((lr1) this.b).c(false);
        ((e) this.c).presentFragment(new yv1((Bundle) this.d));
    }

    @Override
    public final Object q(int i) {
        if (i >= 0) {
            of9 adapter = ((ooa) this.b).h.getAdapter();
            if (adapter instanceof sqa) {
                sqa sqaVar = (sqa) adapter;
                ArrayList arrayList = sqaVar.r;
                if (i < arrayList.size()) {
                    return arrayList.get(i);
                }
                int size = i - arrayList.size();
                wdb wdbVar = sqaVar.s;
                if (wdbVar != null && size < wdbVar.i.size()) {
                    return sqaVar.s.i.get(size);
                }
                return null;
            }
            kqa kqaVar = ((uqa) this.d).i1[0];
            ArrayList arrayList2 = kqaVar.a;
            int i2 = i - kqaVar.m;
            if (i2 >= 0 && i2 < arrayList2.size()) {
                return arrayList2.get(i2);
            }
            return null;
        }
        return null;
    }

    @Override
    public final void q0(vd5 vd5Var) {
        int i;
        int[] iArr;
        int i2;
        r22 r22Var = (r22) this.c;
        ooa ooaVar = (ooa) this.b;
        of9 adapter = ooaVar.h.getAdapter();
        if (adapter == null || ((i = adapter.b()) == 1 && adapter.d(0) == 2)) {
            i = 0;
        }
        int paddingBottom = ooaVar.h.getPaddingBottom();
        vd5Var.j = false;
        vd5Var.k = false;
        vd5Var.l = i;
        vd5Var.m = 0;
        vd5Var.n = paddingBottom;
        int width = ooaVar.h.getWidth();
        for (int i3 : (int[]) vd5Var.c.clone()) {
            int f0 = uqa.f0(i3);
            r22Var.b(width, f0, i3, f0);
            int i4 = r22Var.c;
            if (ooaVar.h.getAdapter() instanceof sqa) {
                i2 = (int) (i4 * 1.25f);
            } else {
                i2 = i4;
            }
            int i5 = r22Var.b;
            int i6 = r22Var.d;
            int i7 = r22Var.c;
            int i8 = r22Var.a;
            vd5Var.p(i3, i4, i2, i5, i6, mq1.i(i8, 1, i5, i7 * i8), 0);
        }
    }

    @Override
    public final void r() {
        ecf ecfVar = (ecf) this.d;
        if (ecfVar.b != ((zfb) this.c)) {
            return;
        }
        ecfVar.i();
        ecfVar.a.a();
    }

    @Override
    public final float s0() {
        return ((ooa) this.b).h.getPaddingTop();
    }

    public final String t(int i, long j, long j2, String str) {
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.d;
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (true) {
            int size = arrayList2.size();
            ArrayList arrayList3 = (ArrayList) this.c;
            if (i2 < size) {
                sb.append((String) arrayList3.get(i2));
                if (((Integer) arrayList2.get(i2)).intValue() == 1) {
                    sb.append(str);
                } else if (((Integer) arrayList2.get(i2)).intValue() == 2) {
                    sb.append(String.format(Locale.US, (String) arrayList.get(i2), Long.valueOf(j)));
                } else if (((Integer) arrayList2.get(i2)).intValue() == 3) {
                    sb.append(String.format(Locale.US, (String) arrayList.get(i2), Integer.valueOf(i)));
                } else if (((Integer) arrayList2.get(i2)).intValue() == 4) {
                    sb.append(String.format(Locale.US, (String) arrayList.get(i2), Long.valueOf(j2)));
                }
                i2++;
            } else {
                sb.append((String) arrayList3.get(arrayList2.size()));
                return sb.toString();
            }
        }
    }

    public final String toString() {
        int i = 0;
        switch (this.a) {
            case 2:
                StringBuilder sb = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                vm7 vm7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    vm7 vm7Var2 = (vm7) obj;
                    if (vm7Var != null) {
                        sb.append(",");
                    }
                    sb.append(vm7Var2.toString());
                    vm7Var = vm7Var2;
                }
                return sb.toString();
            case 3:
                StringBuilder sb2 = new StringBuilder(32);
                sb2.append((String) this.b);
                sb2.append('{');
                dy3 dy3Var = (dy3) this.c;
                String str = "";
                while (true) {
                    dy3Var = (dy3) dy3Var.c;
                    if (dy3Var != null) {
                        Object obj2 = dy3Var.b;
                        sb2.append(str);
                        if (obj2 != null && obj2.getClass().isArray()) {
                            String deepToString = Arrays.deepToString(new Object[]{obj2});
                            sb2.append((CharSequence) deepToString, 1, deepToString.length() - 1);
                        } else {
                            sb2.append(obj2);
                        }
                        str = ", ";
                    } else {
                        sb2.append('}');
                        return sb2.toString();
                    }
                }
                break;
            case 9:
                return (String) this.b;
            default:
                return super.toString();
        }
    }

    @Override
    public final void u(ByteBuffer byteBuffer, MediaCodec.BufferInfo bufferInfo) {
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(bufferInfo.size);
        byteBuffer.position(bufferInfo.offset);
        byteBuffer.limit(bufferInfo.offset + bufferInfo.size);
        allocateDirect.put(byteBuffer).flip();
        MediaCodec.BufferInfo bufferInfo2 = new MediaCodec.BufferInfo();
        bufferInfo2.set(0, bufferInfo.size, bufferInfo.presentationTimeUs, bufferInfo.flags);
        ((ArrayList) this.c).add(allocateDirect);
        ((ArrayList) this.d).add(bufferInfo2);
    }

    @Override
    public final void u0(Canvas canvas, View view, long j) {
        ((ooa) this.b).h.drawChild(canvas, view, j);
    }

    public final ColorStateList x(int i) {
        int resourceId;
        ColorStateList g;
        TypedArray typedArray = (TypedArray) this.c;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0 && (g = pe.g((Context) this.b, resourceId)) != null) {
            return g;
        }
        return typedArray.getColorStateList(i);
    }

    @Override
    public final void y(MediaFormat mediaFormat) {
        this.b = mediaFormat;
    }

    @Override
    public final int y0() {
        return ((ooa) this.b).s.J;
    }

    public final Drawable z(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.c;
        if (typedArray.hasValue(i) && (resourceId = typedArray.getResourceId(i, 0)) != 0) {
            return ypg.a((Context) this.b, resourceId);
        }
        return typedArray.getDrawable(i);
    }

    @Override
    public final void E() {
    }

    @Override
    public final void j() {
    }

    @Override
    public final void k() {
    }

    @Override
    public final void r0() {
    }

    @Override
    public final void onSeekFinished(al alVar) {
    }

    @Override
    public final void onSeekStarted(al alVar) {
    }

    @Override
    public final void onRenderedFirstFrame(al alVar) {
    }

    public wa7(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public wa7(Object obj, Object obj2, Object obj3, byte b, byte b2) {
        this.a = b;
        this.b = obj3;
        this.c = obj;
        this.d = obj2;
    }

    public wa7(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public wa7(qef qefVar, oef oefVar, z33 z33Var) {
        this.a = (byte) 26;
        qefVar.getClass();
        oefVar.getClass();
        z33Var.getClass();
        this.b = qefVar;
        this.c = oefVar;
        this.d = z33Var;
    }

    public wa7(String str, Boolean bool, pe1 pe1Var, String str2) {
        this.a = (byte) 19;
        this.b = str;
        this.c = str2;
        this.d = pe1Var;
    }

    public wa7(ArrayList arrayList) {
        this.a = (byte) 29;
        this.b = DesugarCollections.unmodifiableList(new ArrayList(arrayList));
        this.c = new long[arrayList.size() << 1];
        for (int i = 0; i < arrayList.size(); i++) {
            fxf fxfVar = (fxf) arrayList.get(i);
            int i2 = i << 1;
            long[] jArr = (long[]) this.c;
            jArr[i2] = fxfVar.b;
            jArr[i2 + 1] = fxfVar.c;
        }
        long[] jArr2 = (long[]) this.c;
        long[] copyOf = Arrays.copyOf(jArr2, jArr2.length);
        this.d = copyOf;
        Arrays.sort(copyOf);
    }

    public wa7(View view) {
        this.a = (byte) 24;
        this.d = view;
        p9f p9fVar = new p9f(this, view);
        this.b = p9fVar;
        view.addOnLayoutChangeListener(p9fVar);
    }

    public wa7(String str, mm9[] mm9VarArr) {
        this.a = (byte) 9;
        System.currentTimeMillis();
        this.b = str;
        this.c = mm9VarArr;
        this.d = null;
    }

    public wa7(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.a = (byte) 16;
        this.c = new ArrayDeque();
        this.b = sharedPreferences;
        this.d = scheduledThreadPoolExecutor;
    }

    public wa7(Context context, TypedArray typedArray) {
        this.a = (byte) 18;
        this.b = context;
        this.c = typedArray;
    }

    public wa7(Context context, LocationManager locationManager) {
        this.a = (byte) 22;
        this.d = new Object();
        this.b = context;
        this.c = locationManager;
    }

    public wa7(String str, byte b) {
        this.a = b;
        switch (b) {
            case 4:
                ct4 ct4Var = new ct4();
                ct4Var.r = sm7.n("video/mp2t");
                ct4Var.s = sm7.n(str);
                this.b = new dt4(ct4Var);
                return;
            default:
                dy3 dy3Var = new dy3((byte) 20, false);
                this.c = dy3Var;
                this.d = dy3Var;
                this.b = str;
                return;
        }
    }

    public wa7() {
        this.a = (byte) 12;
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    public wa7(View view, wff wffVar) {
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        this.a = (byte) 27;
        ge geVar = new ge(this, (byte) 21);
        this.b = view;
        this.c = wffVar;
        view.addOnAttachStateChangeListener(geVar);
        if (!view.isAttachedToWindow() || (viewTreeObserver2 = (ViewTreeObserver) this.d) == (viewTreeObserver = view.getViewTreeObserver())) {
            return;
        }
        if (viewTreeObserver2 != null) {
            if (viewTreeObserver2.isAlive()) {
                ((ViewTreeObserver) this.d).removeOnPreDrawListener(wffVar);
            }
            this.d = null;
        }
        this.d = viewTreeObserver;
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnPreDrawListener(wffVar);
        }
    }

    public wa7(byte b) {
        this.a = b;
    }

    public wa7(Object[] objArr, Object[] objArr2) {
        this.a = (byte) 17;
        int length = objArr.length;
        int[] iArr = new int[length];
        HashMap hashMap = new HashMap();
        for (int i = 0; i < length; i++) {
            Object obj = objArr[i];
            Integer num = (Integer) hashMap.get(obj);
            if (num == null) {
                num = Integer.valueOf(hashMap.size());
                hashMap.put(obj, num);
            }
            iArr[i] = num.intValue();
        }
        this.b = iArr;
        this.c = v(objArr, iArr);
        this.d = v(objArr2, iArr);
    }

    public wa7(uqa uqaVar, ooa ooaVar) {
        this.a = (byte) 15;
        this.d = uqaVar;
        this.c = new r22();
        this.b = ooaVar;
    }

    @Override
    public final void h(Canvas canvas, float f, float f2, float f3, float f4, boolean z) {
    }
}
