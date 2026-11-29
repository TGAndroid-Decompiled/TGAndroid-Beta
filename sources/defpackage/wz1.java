package defpackage;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.PhotoViewer;
public abstract class wz1 extends gv3 {
    public bc1 f2;
    public final ChatActivityEnterView g2;

    public wz1(ChatActivityEnterView chatActivityEnterView, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.g2 = chatActivityEnterView;
    }

    @Override
    public final void E() {
        xz1 xz1Var = this.g2.O3;
        if (xz1Var != null) {
            xz1Var.B1();
        }
    }

    @Override
    public final void F() {
        xz1 xz1Var = this.g2.O3;
        if (xz1Var != null) {
            xz1Var.e();
        }
    }

    public final void J(Uri uri, String str) {
        boolean z;
        zv1 zv1Var = this.g2.E3;
        if (zv1Var != null && zv1Var.x()) {
            z = true;
        } else {
            z = false;
        }
        Utilities.e.c(new oo1(this, uri, hm.q0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), z), (byte) 12));
    }

    public final void K(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        zv1 zv1Var = chatActivityEnterView.E3;
        if (zv1Var != null && zv1Var.getParentActivity() != null) {
            lq6 lq6Var = (lq6) arrayList.get(0);
            if (chatActivityEnterView.o3) {
                hm.t1(this);
                hm.d3(new uz1(this, arrayList, file, (byte) 0), 100L);
                return;
            }
            PhotoViewer.r0().T1(null, zv1Var, chatActivityEnterView.K4);
            PhotoViewer.r0().o1(arrayList, 0, 2, false, new vz1(this, lq6Var, file), chatActivityEnterView.E3);
        }
    }

    public final void L(dj4 dj4Var, boolean z, int i, int i2) {
        s67 threadMessage;
        s67 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        zv1 zv1Var = chatActivityEnterView.E3;
        r87 r87Var = chatActivityEnterView.M0;
        u7a u7aVar = null;
        if (r87Var != null) {
            r87Var.f(true);
            chatActivityEnterView.M0 = null;
        }
        ov1 ov1Var = chatActivityEnterView.K3;
        if (ov1Var != null && zv1Var != null && ov1Var.f) {
            zv1Var.vc();
            return;
        }
        ds5 ds5Var = (ds5) dj4Var.b;
        boolean hasMimeType = ds5Var.getDescription().hasMimeType("image/gif");
        k5 k5Var = chatActivityEnterView.S;
        if (hasMimeType) {
            Uri e = ds5Var.e();
            long j = chatActivityEnterView.F3;
            s67 s67Var = chatActivityEnterView.I3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            ov1 ov1Var2 = chatActivityEnterView.K3;
            if (zv1Var != null) {
                u7aVar = zv1Var.X6();
            }
            jaa.S(k5Var, null, null, e, null, "image/gif", j, s67Var, threadMessage2, null, ov1Var2, z, dj4Var, u7aVar);
        } else {
            Uri e2 = ds5Var.e();
            long j2 = chatActivityEnterView.F3;
            s67 s67Var2 = chatActivityEnterView.I3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            if (zv1Var != null) {
                u7aVar = zv1Var.X6();
            }
            jaa.X(k5Var, e2, j2, s67Var2, threadMessage, dj4Var, null, z, 0, u7aVar);
        }
        xz1 xz1Var = chatActivityEnterView.O3;
        if (xz1Var != null) {
            xz1Var.w(null, true, i, i2, 0L);
        }
    }

    @Override
    public final boolean dispatchKeyEvent(android.view.KeyEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz1.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override
    public final wqb getResourcesProvider() {
        return this.g2.K4;
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        zv1 zv1Var = chatActivityEnterView.E3;
        if (zv1Var != null) {
            zv1Var.extendActionMode(menu);
        } else {
            chatActivityEnterView.F0(menu);
        }
    }

    @Override
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (onCreateInputConnection == null) {
            return null;
        }
        try {
            int i = ChatActivityEnterView.f8;
            if (chatActivityEnterView.Q2 != null) {
                z = true;
            } else {
                z = false;
            }
            if (!z && !chatActivityEnterView.b8) {
                yv3.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            } else {
                yv3.b(editorInfo, null);
            }
            return dte.a(onCreateInputConnection, editorInfo, new yc1(this, (byte) 16));
        } catch (Throwable th) {
            fd4.g(th, true);
            return onCreateInputConnection;
        }
    }

    @Override
    public void onMeasure(int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (getMeasuredWidth() == 0 && getMeasuredHeight() == 0) {
            z = true;
        } else {
            z = false;
        }
        ChatActivityEnterView chatActivityEnterView = this.g2;
        chatActivityEnterView.T = z;
        super.onMeasure(i, i2);
        if (chatActivityEnterView.T) {
            int lineCount = getLineCount();
            chatActivityEnterView.U = lineCount;
            if (lineCount > 2 && !TextUtils.isEmpty(getText().toString().trim())) {
                z2 = true;
            } else {
                z2 = false;
            }
            chatActivityEnterView.f2(z2);
            if (chatActivityEnterView.U <= 2 || TextUtils.isEmpty(getText().toString().trim())) {
                z3 = false;
            }
            chatActivityEnterView.m2(z3);
        }
        chatActivityEnterView.T = false;
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        xz1 xz1Var = this.g2.O3;
        if (xz1Var != null) {
            xz1Var.I();
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        bw5 bw5Var;
        ty1 ty1Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.g2;
        xz1 xz1Var = chatActivityEnterView.O3;
        if (xz1Var != null) {
            xz1Var.v();
        }
        ux1 ux1Var = chatActivityEnterView.R0;
        if (ux1Var != null) {
            if (chatActivityEnterView.E3 != null && (ty1Var = chatActivityEnterView.F0) != null && ty1Var.getSelectionEnd() != chatActivityEnterView.F0.getSelectionStart()) {
                z = true;
            } else {
                z = false;
            }
            if (ux1Var.x != z) {
                ux1Var.x = z;
                ux1Var.invalidate();
            }
            if (!z && (bw5Var = chatActivityEnterView.F7) != null) {
                bw5Var.u();
                chatActivityEnterView.F7 = null;
            }
        }
    }

    @Override
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            ChatActivityEnterView chatActivityEnterView = this.g2;
            chatActivityEnterView.M2 = true;
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("image/*") && chatActivityEnterView.Q2 == null) {
                J(primaryClip.getItemAt(0).getUri(), primaryClip.getDescription().getMimeType(0));
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        if (!chatActivityEnterView.t4 && chatActivityEnterView.q4 == null) {
            if (!chatActivityEnterView.A0 && !chatActivityEnterView.U0()) {
                bc1 bc1Var = this.f2;
                if (bc1Var == null) {
                    bc1Var = new bc1(this);
                    this.f2 = bc1Var;
                    bc1Var.h = new Runnable(this) {
                        public final wz1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            wz1 wz1Var = this.b;
                            switch (b) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = wz1Var.g2;
                                    int i2 = ChatActivityEnterView.f8;
                                    chatActivityEnterView2.l2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = wz1Var.g2;
                                    chatActivityEnterView3.a4 = false;
                                    chatActivityEnterView3.r1();
                                    return;
                            }
                        }
                    };
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = hm.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                bc1Var.i = false;
                bc1Var.c = 0;
                bc1Var.a(rectF);
                return this.f2.b(motionEvent);
            } else if (chatActivityEnterView.V0() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.b2(0, false);
                    chatActivityEnterView.V0.r(false);
                    requestFocus();
                }
                if (hm.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                chatActivityEnterView.k2(i, 0, true, true);
                if (chatActivityEnterView.o4) {
                    chatActivityEnterView.c2(false, true, false, true);
                    chatActivityEnterView.a4 = true;
                    hm.d3(new Runnable(this) {
                        public final wz1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            wz1 wz1Var = this.b;
                            switch (b) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = wz1Var.g2;
                                    int i2 = ChatActivityEnterView.f8;
                                    chatActivityEnterView2.l2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = wz1Var.g2;
                                    chatActivityEnterView3.a4 = false;
                                    chatActivityEnterView3.r1();
                                    return;
                            }
                        }
                    }, 200L);
                    return true;
                }
                chatActivityEnterView.r1();
                return true;
            } else {
                try {
                    return super.onTouchEvent(motionEvent);
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            }
        }
        return false;
    }

    @Override
    public final boolean requestFocus(int i, Rect rect) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        if (!chatActivityEnterView.A0 && !chatActivityEnterView.U0()) {
            return false;
        }
        return super.requestFocus(i, rect);
    }

    @Override
    public final boolean requestRectangleOnScreen(Rect rect) {
        rect.bottom = hm.L(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        rpa rpaVar = this.g2.b2;
        if (rpaVar.getForeground() != null) {
            rpaVar.invalidateDrawable(rpaVar.getForeground());
        }
    }
}
