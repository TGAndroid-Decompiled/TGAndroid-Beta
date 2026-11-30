package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.media.RemoteControlClient;
import android.opengl.GLES20;
import android.os.SystemClock;
import android.util.Property;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.OverScroller;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Map;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.Components.ShutterButton;
import org.telegram.ui.LaunchActivity;
import org.webrtc.VideoFrame;
public final class wk7 implements Runnable {
    public final byte a;
    public final Object b;

    public wk7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        TLRPC.User X1;
        int i;
        int S;
        View m;
        int M;
        float f;
        String str;
        int i2;
        int i3;
        d74 d74Var;
        boolean z;
        boolean z2;
        float f2 = 1.0f;
        boolean z3 = true;
        int i4 = 0;
        switch (this.a) {
            case 0:
                bl7 bl7Var = (bl7) this.b;
                String str2 = bl7Var.e2;
                if (str2 != null) {
                    if (bl7Var.h2 >= 0) {
                        ConnectionsManager.getInstance(bl7Var.a).cancelRequest(bl7Var.h2, true);
                        bl7Var.h2 = -1;
                    }
                    Boolean bool = bl7Var.m2;
                    z3 = (bool == null || !bool.booleanValue()) ? false : false;
                    c55 c55Var = new c55(bl7Var, str2, (byte) 9);
                    int i5 = wec.t0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = wv2.r(i5).f0;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        wv2.r(i5).A(0L, false);
                    }
                    ef7 s1 = ef7.s1(i5);
                    String lowerCase = str2.toLowerCase();
                    String J3 = hl.J3(lowerCase);
                    if (arrayList2 != null) {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i6);
                            if (tL_contact != null && (X1 = s1.X1(Long.valueOf(tL_contact.user_id))) != null && ((z3 || !X1.bot) && !jfc.C(X1.id) && !jfc.D(X1))) {
                                String lowerCase2 = jfc.r(X1).toLowerCase();
                                String J32 = hl.J3(lowerCase2);
                                if (!lowerCase2.startsWith(lowerCase) && !jl9.s(" ", lowerCase, lowerCase2) && !J32.startsWith(J3) && !J32.contains(" ".concat(J3))) {
                                    if (X1.usernames != null) {
                                        for (int i7 = 0; i7 < X1.usernames.size(); i7++) {
                                            TLRPC.TL_username tL_username = X1.usernames.get(i7);
                                            if (tL_username != null && tL_username.active) {
                                                String lowerCase3 = tL_username.username.toLowerCase();
                                                if (lowerCase3.startsWith(lowerCase) || jl9.s("_", lowerCase, lowerCase3) || lowerCase3.startsWith(J3) || lowerCase3.contains(" ".concat(J3))) {
                                                    arrayList.add(X1);
                                                }
                                            }
                                        }
                                    } else {
                                        String str3 = X1.username;
                                        if (str3 != null) {
                                            String lowerCase4 = str3.toLowerCase();
                                            if (lowerCase4.startsWith(lowerCase) || jl9.s("_", lowerCase, lowerCase4) || lowerCase4.startsWith(J3) || lowerCase4.contains(" ".concat(J3))) {
                                                arrayList.add(X1);
                                            }
                                        }
                                    }
                                } else {
                                    arrayList.add(X1);
                                }
                            }
                        }
                    }
                    c55Var.a(arrayList);
                    return;
                }
                return;
            case 1:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
                if (musicPlayerService.a != null && MediaController.z().v0 != null) {
                    if (MediaController.z().v0.j0 == -9223372036854775807L) {
                        hl.e3(this, 500L);
                        return;
                    }
                    RemoteControlClient.MetadataEditor editMetadata = musicPlayerService.a.editMetadata(false);
                    editMetadata.putLong(9, MediaController.z().v0.j0 * 1000);
                    editMetadata.apply();
                    RemoteControlClient remoteControlClient = musicPlayerService.a;
                    if (MediaController.z().G()) {
                        i = 2;
                    } else {
                        i = 3;
                    }
                    long max = Math.max(MediaController.z().v0.i0 * 1000, 100L);
                    if (MediaController.z().G()) {
                        f2 = 0.0f;
                    }
                    remoteControlClient.setPlaybackState(i, max, f2);
                    return;
                }
                return;
            case 2:
                a.b.sendBroadcast((Intent) this.b);
                return;
            case 3:
                t44 t44Var = ((ueb) this.b).z0;
                if (t44Var instanceof ppb) {
                    ((ppb) t44Var).getEditText();
                    return;
                }
                return;
            case 4:
                u08 u08Var = (u08) this.b;
                if (u08Var.n && u08Var.isAttachedToWindow()) {
                    u08Var.d();
                    u08Var.postOnAnimation(this);
                    return;
                }
                return;
            case 5:
                ((k28) this.b).d();
                return;
            case 6:
                t98 t98Var = (t98) this.b;
                if (t98Var.A1 && t98Var.R0) {
                    jgb jgbVar = ((agb) t98Var.G1).d;
                    jgbVar.l1 = false;
                    jgbVar.U();
                    return;
                }
                return;
            case 7:
                tb8 tb8Var = (tb8) this.b;
                TextView textView = tb8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                tb8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(tb8Var.a, property, 1.0f));
                tb8Var.d.setDuration(250L);
                tb8Var.d.setInterpolator(new DecelerateInterpolator());
                tb8Var.d.addListener(new sb8(this, (byte) 0));
                tb8Var.d.start();
                return;
            case 8:
                hl8 hl8Var = (hl8) this.b;
                wk7 wk7Var = hl8Var.z0;
                kl8 kl8Var = hl8Var.c0;
                if (kl8Var != null) {
                    EditTextBoldCursor editField = kl8Var.getEditField();
                    if (!hl8Var.V && editField != null && hl8Var.U && !hl8Var.Z && !hl.D && !hl.E && hl.P1()) {
                        editField.requestFocus();
                        hl.F3(editField);
                        hl.r(wk7Var);
                        hl.e3(wk7Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                co8 co8Var = (co8) this.b;
                ArrayList arrayList3 = co8Var.o3;
                if (co8Var.v3) {
                    if (!arrayList3.isEmpty() && (S = RecyclerView.S((pp8) b00.g(1, arrayList3))) >= 0 && (m = co8Var.g3.m(S + 1)) != null) {
                        co8Var.l3 = false;
                        co8Var.C1(m, true);
                        co8Var.z0(0, m.getTop() - ((co8Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), hl.H);
                    }
                    co8Var.D1();
                    return;
                }
                return;
            case 10:
                v19 v19Var = (v19) this.b;
                v19Var.y = true;
                ValueAnimator valueAnimator = v19Var.z;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                v19Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                v19Var.z = ofFloat;
                ofFloat.addUpdateListener(v19Var.b0);
                v19Var.z.setInterpolator(new LinearInterpolator());
                v19Var.z.setDuration(150L);
                v19Var.z.start();
                return;
            case 11:
                x29 x29Var = (x29) this.b;
                CameraView cameraView = x29Var.b;
                if (x29Var.i0 && cameraView != null) {
                    TextureView textureView = cameraView.getTextureView();
                    int width = textureView.getWidth();
                    int height = textureView.getHeight();
                    if (width > 0 && height > 0) {
                        if (width > 720 || height > 720) {
                            float f3 = width;
                            float f4 = height;
                            float min = Math.min(720.0f / f3, 720.0f / f4);
                            width = Math.max(1, (int) (f3 * min));
                            height = Math.max(1, (int) (f4 * min));
                        }
                        Bitmap bitmap = ((x29) this.b).l0;
                        if (bitmap == null || bitmap.getWidth() != width || ((x29) this.b).l0.getHeight() != height) {
                            ((x29) this.b).l0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            textureView.getBitmap(((x29) this.b).l0);
                            x29 x29Var2 = (x29) this.b;
                            ao4 f5 = x29.f(x29Var2.l0, x29Var2.j0, x29Var2.k0, x29Var2.P);
                            if (f5 != null) {
                                hl.d3(new er8(this, f5, (byte) 29));
                                return;
                            }
                        } catch (Throwable th) {
                            ed4.g(th, true);
                        }
                    }
                    if (((x29) this.b).i0) {
                        ((x29) this.b).h0.postDelayed(this, 150L);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ra9 ra9Var = (ra9) this.b;
                o34 o34Var = ra9Var.g2;
                int[] iArr = ra9Var.l2;
                cv1 cv1Var = (cv1) o34Var.d;
                iArr[0] = (int) cv1Var.R9;
                iArr[1] = cv1Var.ab;
                if (ra9Var.i2) {
                    M = -hl.M(12.0f);
                    ra9Var.P0(0.0f, ra9Var.l2[0]);
                } else {
                    M = hl.M(12.0f);
                    ra9Var.P0(0.0f, ra9Var.getMeasuredHeight() - ra9Var.l2[1]);
                }
                ((cv1) ra9Var.g2.d).A0.scrollBy(0, M);
                if (ra9Var.h2) {
                    hl.d3(ra9Var.D2);
                    return;
                }
                return;
            case 13:
                y99 y99Var = (y99) this.b;
                wk7 wk7Var2 = y99Var.j0;
                if (y99Var.n) {
                    hl.r(wk7Var2);
                    hl.e3(wk7Var2, 4000L);
                    return;
                }
                y99Var.V = false;
                y99Var.invalidate();
                return;
            case 14:
                yb9 yb9Var = (yb9) this.b;
                RecyclerView recyclerView = yb9Var.a;
                if (recyclerView != null) {
                    if (yb9Var.g) {
                        recyclerView.scrollBy(0, -yb9Var.i);
                        hl.d3(this);
                        return;
                    } else if (yb9Var.h) {
                        recyclerView.scrollBy(0, yb9Var.i);
                        hl.d3(this);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 15:
                ((kf3) this.b).c();
                return;
            case 16:
                ce9 ce9Var = (ce9) this.b;
                if (ce9Var.f && !ce9Var.E.E) {
                    ce9Var.a();
                    GLES20.glBindFramebuffer(36160, 0);
                    ce9 ce9Var2 = (ce9) this.b;
                    GLES20.glViewport(0, 0, ce9Var2.n, ce9Var2.r);
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    r08 r08Var = ((ce9) this.b).E.c;
                    if (r08Var.r != null) {
                        if (r08Var.D != null && r08Var.F != null && r08Var.E) {
                            GLES20.glBindFramebuffer(36160, 0);
                            iga igaVar = (iga) r08Var.r.get("videoBlur");
                            if (igaVar != null) {
                                GLES20.glUseProgram(igaVar.a);
                                GLES20.glUniformMatrix4fv(igaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(r08Var.y));
                                GLES20.glUniform1f(igaVar.d("flipy"), 0.0f);
                                GLES20.glUniform1i(igaVar.d("texture"), 0);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, r08Var.D.c());
                                GLES20.glTexParameteri(3553, 10241, 9729);
                                GLES20.glUniform1i(igaVar.d("blured"), 1);
                                GLES20.glActiveTexture(33985);
                                yl0 yl0Var = r08Var.F.m;
                                if (yl0Var != null) {
                                    i3 = yl0Var.s[2];
                                } else {
                                    i3 = -1;
                                }
                                GLES20.glBindTexture(3553, i3);
                                if (r08Var.b != null && (r08Var.i instanceof s01)) {
                                    GLES20.glUniform1f(igaVar.d("eraser"), 1.0f);
                                    GLES20.glUniform1i(igaVar.d("mask"), 2);
                                    GLES20.glActiveTexture(33986);
                                    GLES20.glBindTexture(3553, r08Var.g());
                                } else {
                                    GLES20.glUniform1f(igaVar.d("eraser"), 0.0f);
                                }
                                GLES20.glBlendFunc(1, 0);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) r08Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) r08Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                synchronized (r08Var.F.h) {
                                    GLES20.glDrawArrays(5, 0, 4);
                                }
                            }
                        }
                        if (r08Var.b != null) {
                            r08Var.n(r08Var.g(), r08Var.b, (1.0f - (r08Var.I * 0.5f)) - (r08Var.J * 0.5f));
                        } else if (r08Var.c != null) {
                            r08Var.o(r08Var.j(), r08Var.g(), r08Var.c, 1.0f);
                        } else {
                            int j = r08Var.j();
                            Map map = r08Var.r;
                            f = 0.5f;
                            if (r08Var.G) {
                                str = "maskingBlit";
                            } else {
                                str = "blit";
                            }
                            iga igaVar2 = (iga) map.get(str);
                            if (j != 0 && igaVar2 != null) {
                                GLES20.glUseProgram(igaVar2.a);
                                GLES20.glUniformMatrix4fv(igaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(r08Var.y));
                                GLES20.glUniform1f(igaVar2.d("alpha"), 1.0f);
                                if (r08Var.G) {
                                    GLES20.glUniform1i(igaVar2.d("texture"), 1);
                                    GLES20.glUniform1i(igaVar2.d("mask"), 0);
                                    GLES20.glUniform1f(igaVar2.d("preview"), 0.4f);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                    GLES20.glActiveTexture(33985);
                                    GLES20.glBindTexture(3553, r08Var.l.c());
                                } else {
                                    GLES20.glUniform1i(igaVar2.d("texture"), 0);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                }
                                GLES20.glBlendFunc(1, 771);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) r08Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) r08Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                GLES20.glDrawArrays(5, 0, 4);
                                c7f.a();
                            }
                            i2 = r08Var.q;
                            if (i2 != 0 && r08Var.d != null && r08Var.I > 0.0f) {
                                r08Var.o(i2, r08Var.g(), r08Var.d, (r08Var.J * f) + (r08Var.I * f));
                            }
                        }
                        f = 0.5f;
                        i2 = r08Var.q;
                        if (i2 != 0) {
                            r08Var.o(i2, r08Var.g(), r08Var.d, (r08Var.J * f) + (r08Var.I * f));
                        }
                    }
                    GLES20.glBlendFunc(1, 771);
                    ce9 ce9Var3 = (ce9) this.b;
                    ce9Var3.b.eglSwapBuffers(ce9Var3.c, ce9Var3.e);
                    ee9 ee9Var = ((ce9) this.b).E;
                    if (!ee9Var.s) {
                        ee9Var.s = true;
                        hl.d3(new j99(this, (byte) 3));
                    }
                    if (!((ce9) this.b).h) {
                        ((ce9) this.b).h = true;
                        return;
                    }
                    return;
                }
                return;
            case 17:
                ((wi9) this.b).i();
                return;
            case 18:
                do9 do9Var = (do9) this.b;
                OverScroller overScroller = do9Var.p0;
                if (overScroller != null && do9Var.Y != null && overScroller.computeScrollOffset()) {
                    int currX = do9Var.p0.getCurrX();
                    if (currX >= 0) {
                        i4 = currX;
                    }
                    int i8 = do9Var.f0;
                    if (i4 > i8) {
                        i4 = i8;
                    }
                    if (i4 != do9Var.g0) {
                        do9Var.g0 = i4;
                        do9Var.Y.invalidate();
                    }
                    if (!do9Var.p0.isFinished()) {
                        do9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                go9 go9Var = (go9) this.b;
                OverScroller overScroller2 = go9Var.x0;
                if (overScroller2 != null && go9Var.Y != null && overScroller2.computeScrollOffset()) {
                    int currX2 = go9Var.x0.getCurrX();
                    if (currX2 >= 0) {
                        i4 = currX2;
                    }
                    int i9 = go9Var.d0;
                    if (i4 > i9) {
                        i4 = i9;
                    }
                    if (i4 != go9Var.e0) {
                        go9Var.e0 = i4;
                        go9Var.a0(go9Var.V, go9Var.W, go9Var.X);
                        go9Var.Y.invalidate();
                    }
                    if (!go9Var.x0.isFinished()) {
                        go9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                lo9 lo9Var = (lo9) this.b;
                OverScroller overScroller3 = lo9Var.B0;
                if (overScroller3 != null && lo9Var.Y != null && overScroller3.computeScrollOffset()) {
                    int currX3 = lo9Var.B0.getCurrX();
                    if (currX3 >= 0) {
                        i4 = currX3;
                    }
                    int i10 = lo9Var.k0;
                    if (i4 > i10) {
                        i4 = i10;
                    }
                    if (i4 != lo9Var.l0) {
                        lo9Var.l0 = i4;
                        lo9Var.a0(lo9Var.V, lo9Var.W, lo9Var.X);
                        lo9Var.Y.invalidate();
                    }
                    if (!lo9Var.B0.isFinished()) {
                        lo9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                at9 at9Var = (at9) this.b;
                if (at9Var.b0 == 5 && (d74Var = at9Var.X) != null && at9Var.A) {
                    long k = d74Var.k();
                    long j2 = at9Var.L;
                    if (k < j2 || k >= at9Var.M) {
                        at9Var.X.k1(j2);
                    }
                    at9Var.d.getClass();
                    at9Var.i.postDelayed(this, 33L);
                    return;
                }
                return;
            case 22:
                av9 av9Var = (av9) this.b;
                uh8 uh8Var = av9Var.e;
                if (uh8Var != null) {
                    if (!av9Var.b.a(av9Var.s)) {
                        yu9 yu9Var = av9Var.h;
                        if (yu9Var == null) {
                            yu9Var = new yu9();
                            av9Var.h = yu9Var;
                        }
                        VideoFrame videoFrame = yu9Var.b;
                        if (videoFrame != null) {
                            uh8Var.onFrame(videoFrame);
                        }
                    }
                    hl.e3(this, 500L);
                    return;
                }
                return;
            case 23:
                zu9 zu9Var = (zu9) this.b;
                zu9Var.a();
                if (zu9Var.b) {
                    hl.e3(this, 500L);
                    return;
                }
                return;
            case 24:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) this.b;
                if (scrollSlidingTextTabStrip.I) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f6 = (((float) elapsedRealtime) / scrollSlidingTextTabStrip.c0) + scrollSlidingTextTabStrip.T;
                    scrollSlidingTextTabStrip.T = f6;
                    scrollSlidingTextTabStrip.setAnimationIdicatorProgress(scrollSlidingTextTabStrip.O.getInterpolation(f6));
                    float f7 = scrollSlidingTextTabStrip.T;
                    if (f7 > 1.0f) {
                        scrollSlidingTextTabStrip.T = 1.0f;
                        f7 = 1.0f;
                    }
                    if (f7 < 1.0f) {
                        hl.d3(scrollSlidingTextTabStrip.e0);
                        return;
                    }
                    scrollSlidingTextTabStrip.I = false;
                    scrollSlidingTextTabStrip.setEnabled(true);
                    sy9 sy9Var = scrollSlidingTextTabStrip.b;
                    if (sy9Var != null) {
                        sy9Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                l6a l6aVar = (l6a) this.b;
                String str4 = l6aVar.i2;
                if (str4 != null) {
                    l6aVar.b1(l6aVar.m2, str4, false);
                    return;
                }
                return;
            case 26:
                t8a t8aVar = (t8a) this.b;
                t8aVar.a();
                RectF rectF = t8aVar.r;
                t8aVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                hl.e3(t8aVar.E, 1000L);
                return;
            case 27:
                via viaVar = (via) this.b;
                gf0 gf0Var = viaVar.b;
                if (gf0Var == null) {
                    gf0Var = new gf0(viaVar, (byte) 4);
                    viaVar.b = gf0Var;
                }
                int i11 = viaVar.c + 1;
                viaVar.c = i11;
                gf0Var.b = i11;
                viaVar.postDelayed(gf0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            case 28:
                tna tnaVar = (tna) this.b;
                RectF rectF2 = tnaVar.s;
                tnaVar.invalidate(((int) rectF2.left) - 5, ((int) rectF2.top) - 5, ((int) rectF2.right) + 5, ((int) rectF2.bottom) + 5);
                hl.e3(tnaVar.G, 1000L);
                return;
            default:
                ShutterButton shutterButton = (ShutterButton) this.b;
                joa joaVar = shutterButton.e;
                if (joaVar != null) {
                    final l52 l52Var = (l52) joaVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = l52Var.e;
                    s12 s12Var = chatAttachAlertPhotoLayout.b;
                    v52 v52Var = chatAttachAlertPhotoLayout.S;
                    byte b = s12Var.N2;
                    e eVar = s12Var.Z1;
                    if ((b == 2 || (eVar instanceof cv1)) && !chatAttachAlertPhotoLayout.t0 && !s12Var.P1 && chatAttachAlertPhotoLayout.Q != null && !s12Var.A1) {
                        if (eVar == null) {
                            eVar = LaunchActivity.Q();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.x0) {
                                irb.y(null, 2131749301, new e31(chatAttachAlertPhotoLayout.Q, l52Var.c), null);
                            } else if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                chatAttachAlertPhotoLayout.R0 = true;
                                eVar.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 21);
                            } else {
                                for (int i12 = 0; i12 < 2; i12++) {
                                    chatAttachAlertPhotoLayout.T[i12].animate().alpha(0.0f).translationX(hl.M(30.0f)).setDuration(150L).setInterpolator(v43.f).start();
                                }
                                ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.s0.animate().alpha(0.0f).translationX(-hl.M(30.0f)).setDuration(150L);
                                v43 v43Var = v43.f;
                                duration.setInterpolator(v43Var).start();
                                chatAttachAlertPhotoLayout.r0.animate().alpha(0.0f).setDuration(150L).setInterpolator(v43Var).start();
                                e eVar2 = s12Var.Z1;
                                if ((eVar2 instanceof cv1) && ((cv1) eVar2).x()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                l52Var.a = hl.t0(z);
                                hl.S3(v52Var, true);
                                v52Var.setText(hl.h0(0, true, false));
                                chatAttachAlertPhotoLayout.h0 = 0;
                                chatAttachAlertPhotoLayout.i0 = new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        l52 l52Var2 = l52Var;
                                        switch (b2) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = l52Var2.e;
                                                if (chatAttachAlertPhotoLayout2.i0 != null) {
                                                    int i13 = chatAttachAlertPhotoLayout2.h0 + 1;
                                                    chatAttachAlertPhotoLayout2.h0 = i13;
                                                    chatAttachAlertPhotoLayout2.S.setText(hl.h0(i13, true, false));
                                                    hl.e3(chatAttachAlertPhotoLayout2.i0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                hl.e3(l52Var2.e.i0, 1000L);
                                                return;
                                        }
                                    }
                                };
                                hl.e2(eVar.getParentActivity());
                                CameraController cameraController = CameraController.getInstance();
                                Object cameraSessionObject = chatAttachAlertPhotoLayout.Q.getCameraSessionObject();
                                File file = l52Var.a;
                                if (s12Var.N2 != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                cameraController.recordVideo(cameraSessionObject, file, z2, new ce1(l52Var, (byte) 16), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        l52 l52Var2 = l52Var;
                                        switch (b2) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = l52Var2.e;
                                                if (chatAttachAlertPhotoLayout2.i0 != null) {
                                                    int i13 = chatAttachAlertPhotoLayout2.h0 + 1;
                                                    chatAttachAlertPhotoLayout2.h0 = i13;
                                                    chatAttachAlertPhotoLayout2.S.setText(hl.h0(i13, true, false));
                                                    hl.e3(chatAttachAlertPhotoLayout2.i0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                hl.e3(l52Var2.e.i0, 1000L);
                                                return;
                                        }
                                    }
                                }, chatAttachAlertPhotoLayout.Q);
                                chatAttachAlertPhotoLayout.l0.a(koa.b);
                                chatAttachAlertPhotoLayout.Q.runHaptic();
                                return;
                            }
                        }
                    }
                    shutterButton.w = false;
                    return;
                }
                return;
        }
    }
}
