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
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.OverScroller;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Map;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.webrtc.VideoFrame;
public final class zi7 implements Runnable {
    public final byte a;
    public final Object b;

    public zi7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        TLRPC.User X1;
        int U;
        View m;
        int M;
        float f;
        String str;
        int i;
        int i2;
        vc4 vc4Var;
        float f2 = 0.0f;
        int i3 = 2;
        boolean z = true;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ((ej7) this.b).X.animate().alpha(1.0f).setDuration(230L);
                return;
            case 1:
                zu7 zu7Var = (zu7) this.b;
                String str2 = zu7Var.d2;
                if (str2 != null) {
                    if (zu7Var.g2 >= 0) {
                        ConnectionsManager.getInstance(zu7Var.a).cancelRequest(zu7Var.g2, true);
                        zu7Var.g2 = -1;
                    }
                    Boolean bool = zu7Var.l2;
                    z = (bool == null || !bool.booleanValue()) ? false : false;
                    cd5 cd5Var = new cd5(zu7Var, str2, (byte) 11);
                    int i5 = ztc.w0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = gz2.r(i5).i0;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        gz2.r(i5).A(0L, false);
                    }
                    ep7 s1 = ep7.s1(i5);
                    String lowerCase = str2.toLowerCase();
                    String L3 = cm.L3(lowerCase);
                    if (arrayList2 != null) {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i6);
                            if (tL_contact != null && (X1 = s1.X1(Long.valueOf(tL_contact.user_id))) != null && ((z || !X1.bot) && !muc.C(X1.id) && !muc.D(X1))) {
                                String lowerCase2 = muc.r(X1).toLowerCase();
                                String L32 = cm.L3(lowerCase2);
                                if (!lowerCase2.startsWith(lowerCase) && !le9.t(" ", lowerCase, lowerCase2) && !L32.startsWith(L3) && !L32.contains(" ".concat(L3))) {
                                    if (X1.usernames != null) {
                                        for (int i7 = 0; i7 < X1.usernames.size(); i7++) {
                                            TLRPC.TL_username tL_username = X1.usernames.get(i7);
                                            if (tL_username != null && tL_username.active) {
                                                String lowerCase3 = tL_username.username.toLowerCase();
                                                if (lowerCase3.startsWith(lowerCase) || le9.t("_", lowerCase, lowerCase3) || lowerCase3.startsWith(L3) || lowerCase3.contains(" ".concat(L3))) {
                                                    arrayList.add(X1);
                                                }
                                            }
                                        }
                                    } else {
                                        String str3 = X1.username;
                                        if (str3 != null) {
                                            String lowerCase4 = str3.toLowerCase();
                                            if (lowerCase4.startsWith(lowerCase) || le9.t("_", lowerCase, lowerCase4) || lowerCase4.startsWith(L3) || lowerCase4.contains(" ".concat(L3))) {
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
                    cd5Var.a(arrayList);
                    return;
                }
                return;
            case 2:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
                if (musicPlayerService.a != null && MediaController.x().y0 != null) {
                    if (MediaController.x().y0.j0 == -9223372036854775807L) {
                        cm.g3(this, 500L);
                        return;
                    }
                    RemoteControlClient.MetadataEditor editMetadata = musicPlayerService.a.editMetadata(false);
                    editMetadata.putLong(9, MediaController.x().y0.j0 * 1000);
                    editMetadata.apply();
                    RemoteControlClient remoteControlClient = musicPlayerService.a;
                    if (!MediaController.x().G()) {
                        i3 = 3;
                    }
                    long max = Math.max(MediaController.x().y0.i0 * 1000, 100L);
                    if (!MediaController.x().G()) {
                        f2 = 1.0f;
                    }
                    remoteControlClient.setPlaybackState(i3, max, f2);
                    return;
                }
                return;
            case 3:
                a.b.sendBroadcast((Intent) this.b);
                return;
            case 4:
                ca4 ca4Var = ((vsb) this.b).n0;
                if (ca4Var instanceof b4c) {
                    ((b4c) ca4Var).getEditText();
                    return;
                }
                return;
            case 5:
                vc8 vc8Var = (vc8) this.b;
                if (vc8Var.n && vc8Var.isAttachedToWindow()) {
                    vc8Var.d();
                    vc8Var.postOnAnimation(this);
                    return;
                }
                return;
            case 6:
                ((me8) this.b).d();
                return;
            case 7:
                xl8 xl8Var = (xl8) this.b;
                if (xl8Var.o1 && xl8Var.F0) {
                    kub kubVar = ((bub) xl8Var.u1).d;
                    kubVar.o1 = false;
                    kubVar.U();
                    return;
                }
                return;
            case 8:
                vn8 vn8Var = (vn8) this.b;
                TextView textView = vn8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                vn8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(vn8Var.a, property, 1.0f));
                vn8Var.d.setDuration(250L);
                vn8Var.d.setInterpolator(new DecelerateInterpolator());
                vn8Var.d.addListener(new ra8(this, (byte) 9));
                vn8Var.d.start();
                return;
            case 9:
                kx8 kx8Var = (kx8) this.b;
                zi7 zi7Var = kx8Var.C0;
                nx8 nx8Var = kx8Var.f0;
                if (nx8Var != null) {
                    EditTextBoldCursor editField = nx8Var.getEditField();
                    if (!kx8Var.Y && editField != null && kx8Var.X && !kx8Var.c0 && !cm.D && !cm.E && cm.R1()) {
                        editField.requestFocus();
                        cm.H3(editField);
                        cm.r(zi7Var);
                        cm.g3(zi7Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                g09 g09Var = (g09) this.b;
                ArrayList arrayList3 = g09Var.s3;
                if (g09Var.z3) {
                    if (!arrayList3.isEmpty() && (U = RecyclerView.U((t19) y40.g(1, arrayList3))) >= 0 && (m = g09Var.k3.m(U + 1)) != null) {
                        g09Var.p3 = false;
                        g09Var.G1(m, true);
                        g09Var.C0(0, m.getTop() - ((g09Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), cm.H);
                    }
                    g09Var.H1();
                    return;
                }
                return;
            case 11:
                fe9 fe9Var = (fe9) this.b;
                fe9Var.y = true;
                ValueAnimator valueAnimator = fe9Var.z;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                fe9Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                fe9Var.z = ofFloat;
                ofFloat.addUpdateListener(fe9Var.b0);
                fe9Var.z.setInterpolator(new LinearInterpolator());
                fe9Var.z.setDuration(150L);
                fe9Var.z.start();
                return;
            case 12:
                jf9 jf9Var = (jf9) this.b;
                CameraView cameraView = jf9Var.b;
                if (jf9Var.l0 && cameraView != null) {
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
                        Bitmap bitmap = ((jf9) this.b).o0;
                        if (bitmap == null || bitmap.getWidth() != width || ((jf9) this.b).o0.getHeight() != height) {
                            ((jf9) this.b).o0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            textureView.getBitmap(((jf9) this.b).o0);
                            jf9 jf9Var2 = (jf9) this.b;
                            lu4 f5 = jf9.f(jf9Var2.o0, jf9Var2.m0, jf9Var2.n0, jf9Var2.S);
                            if (f5 != null) {
                                cm.f3(new k39(this, f5, (byte) 27));
                                return;
                            }
                        } catch (Throwable th) {
                            pj4.g(th, true);
                        }
                    }
                    if (((jf9) this.b).l0) {
                        ((jf9) this.b).k0.postDelayed(this, 150L);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                bn9 bn9Var = (bn9) this.b;
                w84 w84Var = bn9Var.j2;
                int[] iArr = bn9Var.o2;
                zw1 zw1Var = (zw1) w84Var.e;
                iArr[0] = (int) zw1Var.V9;
                iArr[1] = zw1Var.hb;
                if (bn9Var.l2) {
                    M = -cm.M(12.0f);
                    bn9Var.S0(0.0f, bn9Var.o2[0]);
                } else {
                    M = cm.M(12.0f);
                    bn9Var.S0(0.0f, bn9Var.getMeasuredHeight() - bn9Var.o2[1]);
                }
                ((zw1) bn9Var.j2.e).D0.scrollBy(0, M);
                if (bn9Var.k2) {
                    cm.f3(bn9Var.G2);
                    return;
                }
                return;
            case 14:
                im9 im9Var = (im9) this.b;
                zi7 zi7Var2 = im9Var.m0;
                if (im9Var.n) {
                    cm.r(zi7Var2);
                    cm.g3(zi7Var2, 4000L);
                    return;
                }
                im9Var.b0 = false;
                im9Var.invalidate();
                return;
            case 15:
                go9 go9Var = (go9) this.b;
                RecyclerView recyclerView = go9Var.a;
                if (recyclerView != null) {
                    if (go9Var.g) {
                        recyclerView.scrollBy(0, -go9Var.i);
                        cm.f3(this);
                        return;
                    } else if (go9Var.h) {
                        recyclerView.scrollBy(0, go9Var.i);
                        cm.f3(this);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 16:
                ((hk3) this.b).c();
                return;
            case 17:
                lq9 lq9Var = (lq9) this.b;
                if (lq9Var.f && !lq9Var.H.H) {
                    lq9Var.a();
                    GLES20.glBindFramebuffer(36160, 0);
                    lq9 lq9Var2 = (lq9) this.b;
                    GLES20.glViewport(0, 0, lq9Var2.n, lq9Var2.r);
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    sc8 sc8Var = ((lq9) this.b).H.c;
                    if (sc8Var.r != null) {
                        if (sc8Var.D != null && sc8Var.F != null && sc8Var.E) {
                            GLES20.glBindFramebuffer(36160, 0);
                            xta xtaVar = (xta) sc8Var.r.get("videoBlur");
                            if (xtaVar != null) {
                                GLES20.glUseProgram(xtaVar.a);
                                GLES20.glUniformMatrix4fv(xtaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(sc8Var.y));
                                GLES20.glUniform1f(xtaVar.d("flipy"), 0.0f);
                                GLES20.glUniform1i(xtaVar.d("texture"), 0);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, sc8Var.D.c());
                                GLES20.glTexParameteri(3553, 10241, 9729);
                                GLES20.glUniform1i(xtaVar.d("blured"), 1);
                                GLES20.glActiveTexture(33985);
                                yn0 yn0Var = sc8Var.F.m;
                                if (yn0Var != null) {
                                    i2 = yn0Var.s[2];
                                } else {
                                    i2 = -1;
                                }
                                GLES20.glBindTexture(3553, i2);
                                if (sc8Var.b != null && (sc8Var.i instanceof r21)) {
                                    GLES20.glUniform1f(xtaVar.d("eraser"), 1.0f);
                                    GLES20.glUniform1i(xtaVar.d("mask"), 2);
                                    GLES20.glActiveTexture(33986);
                                    GLES20.glBindTexture(3553, sc8Var.g());
                                } else {
                                    GLES20.glUniform1f(xtaVar.d("eraser"), 0.0f);
                                }
                                GLES20.glBlendFunc(1, 0);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) sc8Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) sc8Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                synchronized (sc8Var.F.h) {
                                    GLES20.glDrawArrays(5, 0, 4);
                                }
                            }
                        }
                        if (sc8Var.b != null) {
                            sc8Var.n(sc8Var.g(), sc8Var.b, (1.0f - (sc8Var.I * 0.5f)) - (sc8Var.J * 0.5f));
                        } else if (sc8Var.c != null) {
                            sc8Var.o(sc8Var.j(), sc8Var.g(), sc8Var.c, 1.0f);
                        } else {
                            int j = sc8Var.j();
                            Map map = sc8Var.r;
                            f = 0.5f;
                            if (sc8Var.G) {
                                str = "maskingBlit";
                            } else {
                                str = "blit";
                            }
                            xta xtaVar2 = (xta) map.get(str);
                            if (j != 0 && xtaVar2 != null) {
                                GLES20.glUseProgram(xtaVar2.a);
                                GLES20.glUniformMatrix4fv(xtaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(sc8Var.y));
                                GLES20.glUniform1f(xtaVar2.d("alpha"), 1.0f);
                                if (sc8Var.G) {
                                    GLES20.glUniform1i(xtaVar2.d("texture"), 1);
                                    GLES20.glUniform1i(xtaVar2.d("mask"), 0);
                                    GLES20.glUniform1f(xtaVar2.d("preview"), 0.4f);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                    GLES20.glActiveTexture(33985);
                                    GLES20.glBindTexture(3553, sc8Var.l.c());
                                } else {
                                    GLES20.glUniform1i(xtaVar2.d("texture"), 0);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                }
                                GLES20.glBlendFunc(1, 771);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) sc8Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) sc8Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                GLES20.glDrawArrays(5, 0, 4);
                                uof.a();
                            }
                            i = sc8Var.q;
                            if (i != 0 && sc8Var.d != null && sc8Var.I > 0.0f) {
                                sc8Var.o(i, sc8Var.g(), sc8Var.d, (sc8Var.J * f) + (sc8Var.I * f));
                            }
                        }
                        f = 0.5f;
                        i = sc8Var.q;
                        if (i != 0) {
                            sc8Var.o(i, sc8Var.g(), sc8Var.d, (sc8Var.J * f) + (sc8Var.I * f));
                        }
                    }
                    GLES20.glBlendFunc(1, 771);
                    lq9 lq9Var3 = (lq9) this.b;
                    lq9Var3.b.eglSwapBuffers(lq9Var3.c, lq9Var3.e);
                    nq9 nq9Var = ((lq9) this.b).H;
                    if (!nq9Var.s) {
                        nq9Var.s = true;
                        cm.f3(new bb9(this, (byte) 17));
                    }
                    if (!((lq9) this.b).h) {
                        ((lq9) this.b).h = true;
                        return;
                    }
                    return;
                }
                return;
            case 18:
                ((av9) this.b).h();
                return;
            case 19:
                j0a j0aVar = (j0a) this.b;
                OverScroller overScroller = j0aVar.s0;
                if (overScroller != null && j0aVar.b0 != null && overScroller.computeScrollOffset()) {
                    int currX = j0aVar.s0.getCurrX();
                    if (currX >= 0) {
                        i4 = currX;
                    }
                    int i8 = j0aVar.i0;
                    if (i4 > i8) {
                        i4 = i8;
                    }
                    if (i4 != j0aVar.j0) {
                        j0aVar.j0 = i4;
                        j0aVar.b0.invalidate();
                    }
                    if (!j0aVar.s0.isFinished()) {
                        j0aVar.b0.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                m0a m0aVar = (m0a) this.b;
                OverScroller overScroller2 = m0aVar.A0;
                if (overScroller2 != null && m0aVar.b0 != null && overScroller2.computeScrollOffset()) {
                    int currX2 = m0aVar.A0.getCurrX();
                    if (currX2 >= 0) {
                        i4 = currX2;
                    }
                    int i9 = m0aVar.g0;
                    if (i4 > i9) {
                        i4 = i9;
                    }
                    if (i4 != m0aVar.h0) {
                        m0aVar.h0 = i4;
                        m0aVar.a0(m0aVar.Y, m0aVar.Z, m0aVar.a0);
                        m0aVar.b0.invalidate();
                    }
                    if (!m0aVar.A0.isFinished()) {
                        m0aVar.b0.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                r0a r0aVar = (r0a) this.b;
                OverScroller overScroller3 = r0aVar.E0;
                if (overScroller3 != null && r0aVar.b0 != null && overScroller3.computeScrollOffset()) {
                    int currX3 = r0aVar.E0.getCurrX();
                    if (currX3 >= 0) {
                        i4 = currX3;
                    }
                    int i10 = r0aVar.n0;
                    if (i4 > i10) {
                        i4 = i10;
                    }
                    if (i4 != r0aVar.o0) {
                        r0aVar.o0 = i4;
                        r0aVar.a0(r0aVar.Y, r0aVar.Z, r0aVar.a0);
                        r0aVar.b0.invalidate();
                    }
                    if (!r0aVar.E0.isFinished()) {
                        r0aVar.b0.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                r5a r5aVar = (r5a) this.b;
                if (r5aVar.k0 == 5 && (vc4Var = r5aVar.e0) != null && r5aVar.E) {
                    long k = vc4Var.k();
                    long j2 = r5aVar.S;
                    if (k < j2 || k >= r5aVar.T) {
                        r5aVar.e0.l1(j2);
                    }
                    r5aVar.d.getClass();
                    r5aVar.i.postDelayed(this, 33L);
                    return;
                }
                return;
            case 23:
                v7a v7aVar = (v7a) this.b;
                xt8 xt8Var = v7aVar.e;
                if (xt8Var != null) {
                    if (!v7aVar.b.a(v7aVar.s)) {
                        t7a t7aVar = v7aVar.h;
                        if (t7aVar == null) {
                            t7aVar = new t7a();
                            v7aVar.h = t7aVar;
                        }
                        VideoFrame videoFrame = t7aVar.b;
                        if (videoFrame != null) {
                            xt8Var.onFrame(videoFrame);
                        }
                    }
                    cm.g3(this, 500L);
                    return;
                }
                return;
            case 24:
                u7a u7aVar = (u7a) this.b;
                u7aVar.a();
                if (u7aVar.b) {
                    cm.g3(this, 500L);
                    return;
                }
                return;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) this.b;
                if (scrollSlidingTextTabStrip.L) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f6 = (((float) elapsedRealtime) / scrollSlidingTextTabStrip.f0) + scrollSlidingTextTabStrip.W;
                    scrollSlidingTextTabStrip.W = f6;
                    scrollSlidingTextTabStrip.setAnimationIdicatorProgress(scrollSlidingTextTabStrip.R.getInterpolation(f6));
                    float f7 = scrollSlidingTextTabStrip.W;
                    if (f7 > 1.0f) {
                        scrollSlidingTextTabStrip.W = 1.0f;
                        f7 = 1.0f;
                    }
                    if (f7 < 1.0f) {
                        cm.f3(scrollSlidingTextTabStrip.h0);
                        return;
                    }
                    scrollSlidingTextTabStrip.L = false;
                    scrollSlidingTextTabStrip.setEnabled(true);
                    rba rbaVar = scrollSlidingTextTabStrip.b;
                    if (rbaVar != null) {
                        rbaVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                nja njaVar = (nja) this.b;
                String str4 = njaVar.h2;
                if (str4 != null) {
                    njaVar.V0(njaVar.l2, str4, false);
                    return;
                }
                return;
            case 27:
                xla xlaVar = (xla) this.b;
                xlaVar.a();
                RectF rectF = xlaVar.r;
                xlaVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                cm.g3(xlaVar.H, 1000L);
                return;
            case 28:
                mwa mwaVar = (mwa) this.b;
                ah0 ah0Var = mwaVar.b;
                if (ah0Var == null) {
                    ah0Var = new ah0(mwaVar, (byte) 4);
                    mwaVar.b = ah0Var;
                }
                int i11 = mwaVar.c + 1;
                mwaVar.c = i11;
                ah0Var.b = i11;
                mwaVar.postDelayed(ah0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            default:
                g1b g1bVar = (g1b) this.b;
                RectF rectF2 = g1bVar.s;
                g1bVar.invalidate(((int) rectF2.left) - 5, ((int) rectF2.top) - 5, ((int) rectF2.right) + 5, ((int) rectF2.bottom) + 5);
                cm.g3(g1bVar.J, 1000L);
                return;
        }
    }
}
