package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import android.widget.ImageView;
import com.google.android.gms.cast.CastDevice;
import j$.util.Objects;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public class yk2 implements hra, tf2, iy9, gb3, sm9 {
    public static volatile yk2 d;
    public static final int[] e = {16843067, 16843068};
    public static final bt7 f = new Object();
    public static final Object h = new Object();
    public static int n;
    public final byte a;
    public Object b;
    public Object c;

    public yk2(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.b = new SparseIntArray();
                this.c = new SparseIntArray();
                return;
            case 10:
                this.b = new y2a((byte) 12);
                this.c = new SparseIntArray();
                return;
            case 11:
                return;
            case 22:
                this.b = new HashSet();
                return;
            default:
                nf1 c = nf1.c(a.b);
                dz1 dz1Var = new dz1((byte) 15);
                c.getClass();
                mif.e("Must be called from the main thread.");
                gra graVar = c.c;
                graVar.getClass();
                try {
                    t0e t0eVar = graVar.a;
                    bwd bwdVar = new bwd(dz1Var);
                    Parcel R = t0eVar.R();
                    l6e.d(R, bwdVar);
                    t0eVar.V(R, 4);
                } catch (RemoteException e2) {
                    gra.c.a(e2, "Unable to call %s on %s.", "addCastStateListener", t0e.class.getSimpleName());
                }
                this.b = new p97((byte) 26);
                gra b2 = c.b();
                this.c = b2;
                b2.a(this);
                e0(b2.c());
                return;
        }
    }

    public static yk2 A() {
        yk2 yk2Var;
        yk2 yk2Var2 = d;
        if (yk2Var2 == null) {
            synchronized (yk2.class) {
                yk2Var = d;
                if (yk2Var == null) {
                    yk2Var = new yk2((byte) 0);
                    d = yk2Var;
                }
            }
            return yk2Var;
        }
        return yk2Var2;
    }

    public static boolean G(defpackage.h34 r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk2.G(h34, android.text.Editable, int, int, boolean):boolean");
    }

    public static defpackage.yk2 g(android.content.Context r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk2.g(android.content.Context):yk2");
    }

    public static boolean l(Editable editable, KeyEvent keyEvent, boolean z) {
        vqc[] vqcVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (vqcVarArr = (vqc[]) editable.getSpans(selectionStart, selectionEnd, vqc.class)) != null && vqcVarArr.length > 0) {
                for (vqc vqcVar : vqcVarArr) {
                    int spanStart = editable.getSpanStart(vqcVar);
                    int spanEnd = editable.getSpanEnd(vqcVar);
                    if (z) {
                        if (spanStart == selectionStart) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                        if (selectionStart <= spanStart && selectionStart < spanEnd) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                    } else {
                        if (spanEnd == selectionStart) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                        if (selectionStart <= spanStart) {
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override
    public final void B(int i) {
        ((y56) this.b).v();
        zw1 zw1Var = (zw1) this.c;
        if (i == 0) {
            if (zw1Var.getMessagesController().p2(zw1Var.o6, zw1Var.c(), null)) {
                zw1Var.Nc(true);
            }
            if (d51.a(zw1Var)) {
                d51.z(zw1Var, 4, i, zw1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        zw1Var.getNotificationsController().H(zw1Var.o6, i, zw1Var.c());
        if (d51.a(zw1Var)) {
            d51.z(zw1Var, 5, i, zw1Var.getResourceProvider()).j();
        }
    }

    @Override
    public final void C(aqa aqaVar, int i) {
        Log.d("CAST_SESSION", "onSessionResumeFailed " + ((rf1) aqaVar).a() + " " + i);
    }

    @Override
    public final void D(mm0 mm0Var) {
        ta2 ta2Var = (ta2) this.c;
        d42 d42Var = ta2Var.d;
        e eVar = d42Var.n1;
        if (eVar != null && mm0Var != null && (mm0Var.b instanceof TL_iv.pageBlockMap) && cm.K1(eVar)) {
            d42 d42Var2 = new d42(ta2Var.getContext(), d42Var.n1, false, false, false, null);
            d42Var2.g3 = new e4g((byte) 15);
            d42Var2.T0 = true;
            d42Var2.E2.setVisibility(8);
            d42Var2.y4 = new df(ta2Var, mm0Var, d42Var2, (byte) 26);
            d42Var2.u0();
            d42Var2.show();
        }
    }

    @Override
    public final void E(int i) {
        ta2 ta2Var = (ta2) this.c;
        ta2Var.d.q1(ta2Var, i);
        ta2Var.x0();
        ta2Var.s0();
    }

    @Override
    public final void F(aqa aqaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartFailed " + ((rf1) aqaVar).a() + " " + i);
    }

    public final boolean H(CharSequence charSequence, int i, int i2, l34 l34Var) {
        byte b;
        if (l34Var.c == 0) {
            vf3 vf3Var = (vf3) this.c;
            hs7 b2 = l34Var.b();
            int a = b2.a(8);
            if (a != 0) {
                b2.b.getShort(a + b2.a);
            }
            vf3Var.getClass();
            ThreadLocal threadLocal = vf3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = vf3Var.a;
            String sb2 = sb.toString();
            int i3 = ja8.a;
            if (textPaint.hasGlyph(sb2)) {
                b = 2;
            } else {
                b = 1;
            }
            l34Var.c = b;
        }
        if (l34Var.c != 2) {
            return false;
        }
        return true;
    }

    public final boolean I() {
        if (((xk2) ((p97) this.b).d) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void J(jy9 jy9Var, View view) {
        ta2 ta2Var = (ta2) this.c;
        y56 y56Var = new y56(ta2Var, (f6c) this.b, view, false, false, true);
        y56Var.h0 = true;
        e eVar = ta2Var.d.n1;
        ta2Var.getContext();
        ta2Var.W = xy9.b(y56Var, eVar, jy9Var, true);
    }

    @Override
    public final void K() {
        py9 py9Var = ((ta2) this.c).O;
        if (py9Var != null) {
            int i = 0;
            py9Var.e(false, true);
            int i2 = py9Var.f0;
            if (i2 != 2) {
                i = i2;
            }
            py9Var.g(i, true);
        }
    }

    @Override
    public final void L(aqa aqaVar, String str) {
        Log.d("CAST_SESSION", "onSessionResuming " + ((rf1) aqaVar).a() + " " + str);
    }

    public void M(AttributeSet attributeSet, int i) {
        AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
        e29 T = e29.T(absSeekBar.getContext(), attributeSet, e, i);
        Drawable H = T.H(0);
        if (H != null) {
            if (H instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) H;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i2 = 0; i2 < numberOfFrames; i2++) {
                    Drawable c0 = c0(animationDrawable.getFrame(i2), true);
                    c0.setLevel(10000);
                    animationDrawable2.addFrame(c0, animationDrawable.getDuration(i2));
                }
                animationDrawable2.setLevel(10000);
                H = animationDrawable2;
            }
            absSeekBar.setIndeterminateDrawable(H);
        }
        Drawable H2 = T.H(1);
        if (H2 != null) {
            absSeekBar.setProgressDrawable(c0(H2, false));
        }
        T.X();
    }

    public final void N(i9 i9Var) {
        zpa zpaVar = (zpa) this.b;
        ((ActionMode.Callback) zpaVar.b).onDestroyActionMode(zpaVar.v(i9Var));
        cq cqVar = (cq) this.c;
        if (cqVar.I != null) {
            cqVar.f.getDecorView().removeCallbacks(cqVar.J);
        }
        if (cqVar.H != null) {
            t3d t3dVar = cqVar.K;
            if (t3dVar != null) {
                t3dVar.b();
            }
            t3d a = c2d.a(cqVar.H);
            a.a(0.0f);
            cqVar.K = a;
            a.d(new sp(this, (byte) 2));
        }
        cqVar.y = null;
        ViewGroup viewGroup = cqVar.N;
        WeakHashMap weakHashMap = c2d.a;
        s1d.c(viewGroup);
        cqVar.w();
    }

    @Override
    public final void P(aqa aqaVar, String str) {
        rf1 rf1Var = (rf1) aqaVar;
        Log.d("CAST_SESSION", "onSessionStarted " + rf1Var.a() + " " + str);
        e0(rf1Var);
    }

    @Override
    public final y56 Q(View view) {
        ta2 ta2Var = (ta2) this.c;
        y56 y56Var = new y56(ta2Var, (f6c) this.b, view, false, false, true);
        ta2Var.W = y56Var;
        return y56Var;
    }

    @Override
    public final void R() {
        ta2 ta2Var = (ta2) this.c;
        ta2Var.u0();
        ta2Var.v0();
    }

    @Override
    public final void S(hy9 hy9Var, View view) {
        ta2 ta2Var = (ta2) this.c;
        y56 y56Var = new y56(ta2Var, (f6c) this.b, view, false, false, true);
        y56Var.h0 = true;
        ta2Var.W = xy9.c(y56Var, ta2Var.d.n1, ta2Var.getContext(), (f6c) this.b, hy9Var, true);
    }

    public final void U(long j, File file) {
        synchronized (((l40) this.c).c) {
            ((l40) this.c).d.put(Long.valueOf(j), file);
        }
    }

    public final void V(long j, File file) {
        synchronized (((l40) this.c).c) {
            ((l40) this.c).d.put(Long.valueOf(j), file);
        }
        ((l40) this.c).a.post(new k40(this, j, (a07) this.b, file, (byte) 1));
    }

    public final boolean W(i9 i9Var, de7 de7Var) {
        ViewGroup viewGroup = ((cq) this.c).N;
        WeakHashMap weakHashMap = c2d.a;
        s1d.c(viewGroup);
        zpa zpaVar = (zpa) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) zpaVar.b;
        vxb v = zpaVar.v(i9Var);
        j3b j3bVar = (j3b) zpaVar.e;
        Menu menu = (Menu) j3bVar.get(de7Var);
        if (menu == null) {
            menu = new bf7((Context) zpaVar.c, de7Var);
            j3bVar.put(de7Var, menu);
        }
        return callback.onPrepareActionMode(v, menu);
    }

    public final void X(Exception exc, boolean z) {
        int i;
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        uz5 q = uz5.q(hashSet);
        hashSet.clear();
        xu4 listIterator = q.listIterator(0);
        while (listIterator.hasNext()) {
            ef3 ef3Var = (ef3) listIterator.next();
            ef3Var.getClass();
            if (z) {
                i = 1;
            } else {
                i = 3;
            }
            ef3Var.l(i, exc);
        }
    }

    public final void Y(tv4 tv4Var) {
        uk0 uk0Var = (uk0) this.c;
        pf9 pf9Var = (pf9) this.b;
        int i = tv4Var.b;
        if (i == 0) {
            uk0Var.execute(new vbe(pf9Var, tv4Var.a, (byte) 3));
        } else {
            uk0Var.execute(new rw(pf9Var, i));
        }
    }

    public final void Z(ef3 ef3Var) {
        ((HashSet) this.b).add(ef3Var);
        if (((ef3) this.c) != null) {
            return;
        }
        this.c = ef3Var;
        bc4 c = ef3Var.b.c();
        ef3Var.z = c;
        cf3 cf3Var = ef3Var.s;
        String str = ovc.a;
        c.getClass();
        cf3Var.getClass();
        cf3Var.obtainMessage(1, new df3(im6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), c)).sendToTarget();
    }

    public final void a0() {
        try {
            ((FileLock) this.c).release();
            ((FileChannel) this.b).close();
        } catch (IOException e2) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e2);
        }
    }

    @Override
    public final boolean b(float r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yk2.b(float):boolean");
    }

    public final void b0(dl2 dl2Var) {
        al2 al2Var;
        dl2 dl2Var2;
        Log.d("CAST_CONTROLLER", "set current media");
        p97 p97Var = (p97) this.b;
        dl2 dl2Var3 = (dl2) p97Var.c;
        if (hp.w()) {
            if (dl2Var3 == null) {
                if (dl2Var == null) {
                    return;
                }
            } else {
                ArrayList arrayList = dl2Var3.a;
                if (dl2Var != null && arrayList.size() == dl2Var.a.size()) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        cl2 b = dl2Var3.b(i);
                        cl2 b2 = dl2Var.b(i);
                        if (b == null) {
                            if (b2 == null) {
                            }
                        } else if (b2 != null && Objects.equals(b.a, b2.a) && Objects.equals(b.b, b2.b) && Objects.equals(b.c, b2.c) && b.d.equals(b2.d) && b.e == b2.e && b.f == b2.f) {
                        }
                    }
                    return;
                }
            }
        }
        if (((xk2) p97Var.d) != null && dl2Var != null) {
            p97Var.j(dl2Var);
        }
        if (((xk2) p97Var.d) != null && (dl2Var2 = (dl2) p97Var.c) != null) {
            p97Var.l0(dl2Var2);
        }
        if (dl2Var != null && dl2Var.a.size() > 0 && !dl2Var.b(0).a.startsWith("audio/") && (al2Var = (al2) p97Var.b) != null) {
            al2Var.k(null, null);
        }
        xk2 xk2Var = (xk2) p97Var.d;
        if (xk2Var != null && dl2Var != null) {
            xk2Var.d = dl2Var;
            xk2Var.g = 0;
            xk2Var.h = 0;
            xk2Var.p();
        }
        p97Var.c = dl2Var;
    }

    @Override
    public final void c(aqa aqaVar, int i) {
        Log.d("CAST_SESSION", "onSessionEnded " + ((rf1) aqaVar).a() + " " + i);
        ((p97) this.b).r0(null);
    }

    public final Drawable c0(Drawable drawable, boolean z) {
        boolean z2;
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            Drawable[] drawableArr = new Drawable[numberOfLayers];
            for (int i = 0; i < numberOfLayers; i++) {
                int id = layerDrawable.getId(i);
                Drawable drawable2 = layerDrawable.getDrawable(i);
                if (id != 16908301 && id != 16908303) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                drawableArr[i] = c0(drawable2, z2);
            }
            LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
            for (int i2 = 0; i2 < numberOfLayers; i2++) {
                layerDrawable2.setId(i2, layerDrawable.getId(i2));
                layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
                layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
                layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
                layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
                layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
                layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
                layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
                layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
                layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
            }
            return layerDrawable2;
        } else if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.c) == null) {
                this.c = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            if (z) {
                return new ClipDrawable(shapeDrawable, 3, 1);
            }
            return shapeDrawable;
        } else {
            return drawable;
        }
    }

    @Override
    public final ib3 createDataSource() {
        return new bf3((Context) this.b, ((pp4) this.c).createDataSource());
    }

    @Override
    public final void d(g2a g2aVar, String str) {
        ta2 ta2Var = (ta2) this.c;
        igc igcVar = ta2Var.P;
        if (igcVar == null) {
            f6c f6cVar = (f6c) this.b;
            igcVar = new igc(new oa2(this, f6cVar, (byte) 0), f6cVar);
            ta2Var.P = igcVar;
        }
        igcVar.e(g2aVar, str);
    }

    public final rkc d0(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.b;
            if (i2 < iArr.length) {
                if (i == iArr[i2]) {
                    return ((m9a[]) this.c)[i2];
                }
                i2++;
            } else {
                v0e.d("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new eu3();
            }
        }
    }

    @Override
    public final void dismiss() {
        ((y56) this.b).v();
    }

    @Override
    public final void e() {
        switch (this.a) {
            case 26:
                Point point = cm.q;
                if (point.x > point.y) {
                    ((bp3) this.c).finishPreviewFragment();
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final void e0(rf1 rf1Var) {
        String str;
        String M0;
        p97 p97Var = (p97) this.b;
        if (rf1Var != null) {
            mif.e("Must be called from the main thread.");
            tp9 tp9Var = rf1Var.j;
            String a = rf1Var.a();
            if (!TextUtils.isEmpty(a) && tp9Var != null) {
                xk2 xk2Var = (xk2) p97Var.d;
                if (xk2Var == null || !TextUtils.equals(xk2Var.c.a(), a)) {
                    p97Var.r0(new xk2(rf1Var, (gra) this.c, tp9Var));
                    mif.e("Must be called from the main thread.");
                    CastDevice castDevice = rf1Var.k;
                    if (castDevice != null) {
                        str = castDevice.d;
                    } else {
                        str = null;
                    }
                    PhotoViewer q0 = PhotoViewer.q0();
                    al2.h();
                    if (q0.I != null && q0.i0 != null && q0.V0()) {
                        d51 d51Var = new d51(q0.i0, new y93());
                        if (!TextUtils.isEmpty(str)) {
                            M0 = on6.a0(null, null, 2131752061, str);
                        } else {
                            M0 = on6.M0(2131752062, null);
                        }
                        d51Var.Q(2131624029, 36, M0).j();
                    }
                }
            }
        }
    }

    @Override
    public final boolean mo9f(float f2, float f3, int i, View view) {
        switch (this.a) {
            case 26:
                bp3 bp3Var = (bp3) this.c;
                if (view instanceof yk3) {
                    yk3 yk3Var = (yk3) view;
                    if (yk3Var.q2) {
                        bp3Var.q5(yk3Var.getDialogId(), view);
                        return true;
                    }
                }
                po3 po3Var = bp3Var.D0;
                if (po3Var != null && po3Var.getVisibility() == 0 && bp3Var.D0.n) {
                    return false;
                }
                return bp3Var.L4(view, i, f2, ((ap3) this.b).d);
            default:
                Rect rect = (Rect) this.b;
                h04 h04Var = (h04) this.c;
                if (h04Var.getParentActivity() != null && (view instanceof fo5)) {
                    ((ImageView) view.getTag(2131296587)).getHitRect(rect);
                    if (!rect.contains((int) f2, (int) f3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(h04Var.getParentActivity());
                        alertDialog$Builder.e(new CharSequence[]{on6.M0(2131751557, null)}, new c04(this, i, (byte) 0));
                        h04Var.showDialog(alertDialog$Builder.a);
                        return true;
                    }
                }
                return false;
        }
    }

    public final int f0(int i) {
        synchronized (h) {
            int i2 = ((SparseIntArray) this.b).get(i, -1);
            if (i2 != -1) {
                return i2;
            }
            int i3 = n;
            n = i3 + 1;
            ((SparseIntArray) this.b).append(i, i3);
            ((SparseIntArray) this.c).append(i3, i);
            return i3;
        }
    }

    public final void h() {
        String str = (String) this.b;
        try {
            new File((File) ((wk4) this.c).c, str).createNewFile();
        } catch (IOException e2) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e2);
        }
    }

    @Override
    public final void i(aqa aqaVar) {
        rf1 rf1Var = (rf1) aqaVar;
        Log.d("CAST_SESSION", "onSessionStarting " + rf1Var.a());
        e0(rf1Var);
    }

    @Override
    public final void j(float f2) {
        switch (this.a) {
            case 26:
                Point point = cm.q;
                if (point.x > point.y) {
                    ((bp3) this.c).movePreviewFragment(f2);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(aqa aqaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartSuspended " + ((rf1) aqaVar).a() + " " + i);
    }

    @Override
    public final void m(int i) {
        ((ta2) this.c).k0(74, i);
    }

    @Override
    public final void n() {
        int i;
        ta2 ta2Var = (ta2) this.c;
        ky9 ky9Var = ta2Var.N;
        py9 py9Var = ta2Var.O;
        if (py9Var != null) {
            xx9 xx9Var = ky9Var.z3;
            if (xx9Var != null && xx9Var.w() && ky9Var.L4()) {
                i = 1;
            } else {
                i = 0;
            }
            if (py9Var.e0 == 2) {
                py9Var.f0 = i;
            } else {
                py9Var.g(i, true);
            }
            if (i != 0) {
                ta2Var.t0();
            }
        }
        ta2Var.w0();
    }

    public final void o(ud3 ud3Var) {
        synchronized (ud3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new d50(this, ud3Var, (byte) 0));
        }
    }

    @Override
    public final void onContentChanged() {
        ta2 ta2Var = (ta2) this.c;
        py9 py9Var = ta2Var.O;
        if (py9Var != null) {
            py9Var.setSendLoading(ta2Var.N.p3());
        }
        ta2Var.r0(true);
        ta2Var.v0();
        ja2 ja2Var = ta2Var.p0;
        cm.r(ja2Var);
        cm.g3(ja2Var, 1000L);
    }

    public final ArrayList p() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        Context context = (Context) this.b;
        Class cls = (Class) ((uu6) this.c).a;
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, cls), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", cls + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
        }
        for (String str2 : arrayList) {
            arrayList2.add(new iu2(str2, (byte) 0));
        }
        return arrayList2;
    }

    @Override
    public final void q() {
        ((y56) this.b).v();
        zw1 zw1Var = (zw1) this.c;
        zw1Var.Nc(true);
        d51.A(zw1Var, zw1Var.getMessagesController().p2(zw1Var.o6, zw1Var.c(), null), zw1Var.Ka).j();
    }

    @Override
    public final void r() {
        py9 py9Var = ((ta2) this.c).O;
        if (py9Var != null) {
            int i = py9Var.e0;
            if (i == 2) {
                i = 0;
            }
            py9Var.f0 = i;
            py9Var.e(false, false);
            py9Var.g(2, true);
        }
    }

    @Override
    public final void s() {
        ((y56) this.b).v();
        zw1 zw1Var = (zw1) this.c;
        if (zw1Var.o6 != 0 && zw1Var.j4 != 3) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", zw1Var.o6);
            if (zw1Var.c() != 0) {
                bundle.putLong("topic_id", zw1Var.c());
            }
            zw1Var.presentFragment(new za9(bundle, zw1Var.Ka));
        }
    }

    @Override
    public final void t(aqa aqaVar) {
        Log.d("CAST_SESSION", "onSessionEnding " + ((rf1) aqaVar).a());
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                try {
                    ml0 ml0Var = (ml0) this.c;
                    if (ml0Var == null) {
                        ml0Var = ((p97) this.b).I();
                        this.c = ml0Var;
                    }
                    return ml0Var.toString();
                } catch (d18 unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    public final ev7 u(int i, long j, boolean z) {
        y2a y2aVar = (y2a) this.b;
        if (i > 0) {
            i = ((SparseIntArray) this.c).get(i, 0);
        }
        Object obj = null;
        if (i == 0) {
            return null;
        }
        long j2 = i;
        LongSparseArray U = y2aVar.U(j, 0L);
        if (U != null) {
            obj = U.get(j2);
        }
        ev7 ev7Var = (ev7) obj;
        if (ev7Var == null && z) {
            ev7 ev7Var2 = new ev7();
            y2aVar.c0(j, 0L, j2, ev7Var2);
            return ev7Var2;
        }
        return ev7Var;
    }

    public final pe4 v(Object... objArr) {
        Constructor a;
        synchronized (((AtomicBoolean) this.c)) {
            if (!((AtomicBoolean) this.c).get()) {
                try {
                    try {
                        a = ((ie3) this.b).a();
                    } catch (Exception e2) {
                        throw new RuntimeException("Error instantiating extension", e2);
                    }
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.c).set(true);
                }
            }
            a = null;
        }
        if (a == null) {
            return null;
        }
        try {
            return (pe4) a.newInstance(objArr);
        } catch (Exception e3) {
            au3.f("Unexpected error creating extractor", e3);
            return null;
        }
    }

    @Override
    public final void w() {
        int i;
        ((y56) this.b).v();
        zw1 zw1Var = (zw1) this.c;
        i = ((e) zw1Var).currentAccount;
        SharedPreferences sharedPreferences = ep7.s1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + t38.p(zw1Var.o6, zw1Var.c(), false), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + t38.p(zw1Var.o6, zw1Var.c(), false), z2).apply();
        if (d51.a(zw1Var)) {
            d51.S(z ? 1 : 0, zw1Var.getResourceProvider(), zw1Var).j();
        }
        zw1Var.Gd(false);
    }

    @Override
    public final void x(yv9 yv9Var, boolean z) {
        ((ta2) this.c).d.A0(yv9Var, z);
    }

    @Override
    public final void y() {
        ta2 ta2Var = (ta2) this.c;
        if (ta2Var.getCurrentItemTop() != ta2Var.a0) {
            ta2Var.d.q1(ta2Var, 0);
        }
        ta2Var.x0();
        ta2Var.s0();
    }

    @Override
    public final void z(aqa aqaVar, boolean z) {
        Log.d("CAST_SESSION", "onSessionResumed " + ((rf1) aqaVar).a() + " " + z);
    }

    private final void O() {
    }

    @Override
    public final void a() {
    }

    private final void T(float f2) {
    }

    public yk2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public yk2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public yk2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public yk2(wk4 wk4Var) {
        this.a = (byte) 2;
        this.b = wk4Var;
        this.c = f;
    }

    public yk2(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 25:
                this.b = context;
                this.c = null;
                return;
            default:
                pp4 pp4Var = new pp4((byte) 5);
                this.b = context.getApplicationContext();
                this.c = pp4Var;
                return;
        }
    }

    public yk2(zpa zpaVar, e4g e4gVar, vf3 vf3Var) {
        this.a = (byte) 29;
        this.b = zpaVar;
        this.c = vf3Var;
    }

    public yk2(Handler handler, h50 h50Var) {
        this.a = (byte) 7;
        if (h50Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = h50Var;
    }

    public yk2(EditText editText) {
        this.a = (byte) 28;
        this.b = editText;
        x44 x44Var = new x44(editText);
        this.c = x44Var;
        editText.addTextChangedListener(x44Var);
        if (g34.b == null) {
            synchronized (g34.a) {
                if (g34.b == null) {
                    ?? factory = new Editable.Factory();
                    try {
                        g34.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, g34.class.getClassLoader());
                    } catch (Throwable unused) {
                    }
                    g34.b = factory;
                }
            }
        }
        editText.setEditableFactory(g34.b);
    }

    public yk2(zi3 zi3Var) {
        this.a = (byte) 24;
        this.c = zi3Var;
    }

    public yk2(ie3 ie3Var) {
        this.a = (byte) 23;
        this.b = ie3Var;
        this.c = new AtomicBoolean(false);
    }

    public yk2(h04 h04Var) {
        this.a = (byte) 27;
        this.c = h04Var;
        this.b = new Rect();
    }
}
