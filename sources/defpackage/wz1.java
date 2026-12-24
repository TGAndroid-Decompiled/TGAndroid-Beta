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
public abstract class wz1 extends zw3 {
    public kc1 f2;
    public final ChatActivityEnterView g2;

    public wz1(ChatActivityEnterView chatActivityEnterView, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.g2 = chatActivityEnterView;
    }

    @Override
    public final void F() {
        xz1 xz1Var = this.g2.O3;
        if (xz1Var != null) {
            xz1Var.k1();
        }
    }

    @Override
    public final void G() {
        xz1 xz1Var = this.g2.O3;
        if (xz1Var != null) {
            xz1Var.d();
        }
    }

    public final void K(Uri uri, String str) {
        boolean z;
        zv1 zv1Var = this.g2.E3;
        if (zv1Var != null && zv1Var.z()) {
            z = true;
        } else {
            z = false;
        }
        Utilities.e.b(new op1(this, uri, bm.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), z), (byte) 9));
    }

    public final void L(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        zv1 zv1Var = chatActivityEnterView.E3;
        if (zv1Var != null && zv1Var.getParentActivity() != null) {
            xv6 xv6Var = (xv6) arrayList.get(0);
            if (chatActivityEnterView.o3) {
                bm.x1(this);
                bm.h3(new uz1(this, arrayList, file, (byte) 0), 100L);
                return;
            }
            PhotoViewer.s0().U1(null, zv1Var, chatActivityEnterView.K4);
            PhotoViewer.s0().p1(arrayList, 0, 2, false, new vz1(this, xv6Var, file), chatActivityEnterView.E3);
        }
    }

    public final void M(pr4 pr4Var, boolean z, int i, int i2) {
        fc7 threadMessage;
        fc7 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        zv1 zv1Var = chatActivityEnterView.E3;
        fe7 fe7Var = chatActivityEnterView.M0;
        zfa zfaVar = null;
        if (fe7Var != null) {
            fe7Var.f(true);
            chatActivityEnterView.M0 = null;
        }
        ov1 ov1Var = chatActivityEnterView.K3;
        if (ov1Var != null && zv1Var != null && ov1Var.f) {
            zv1Var.wc();
            return;
        }
        ex5 ex5Var = (ex5) pr4Var.b;
        boolean hasMimeType = ex5Var.getDescription().hasMimeType("image/gif");
        k5 k5Var = chatActivityEnterView.S;
        if (hasMimeType) {
            Uri f = ex5Var.f();
            long j = chatActivityEnterView.F3;
            fc7 fc7Var = chatActivityEnterView.I3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            ov1 ov1Var2 = chatActivityEnterView.K3;
            if (zv1Var != null) {
                zfaVar = zv1Var.W6();
            }
            pia.S(k5Var, null, null, f, null, "image/gif", j, fc7Var, threadMessage2, null, ov1Var2, z, pr4Var, zfaVar);
        } else {
            Uri f2 = ex5Var.f();
            long j2 = chatActivityEnterView.F3;
            fc7 fc7Var2 = chatActivityEnterView.I3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            if (zv1Var != null) {
                zfaVar = zv1Var.W6();
            }
            pia.X(k5Var, f2, j2, fc7Var2, threadMessage, pr4Var, null, z, 0, zfaVar);
        }
        xz1 xz1Var = chatActivityEnterView.O3;
        if (xz1Var != null) {
            xz1Var.u(null, true, i, i2, 0L);
        }
    }

    @Override
    public final boolean dispatchKeyEvent(android.view.KeyEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wz1.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override
    public final k0c getResourcesProvider() {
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
            int i = ChatActivityEnterView.V7;
            if (chatActivityEnterView.Q2 != null) {
                z = true;
            } else {
                z = false;
            }
            if (!z && !chatActivityEnterView.R7) {
                wx3.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            } else {
                wx3.b(editorInfo, null);
            }
            return j4f.a(onCreateInputConnection, editorInfo, new bf1(this, (byte) 13));
        } catch (Throwable th) {
            zf4.g(th, true);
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
            chatActivityEnterView.d2(z2);
            if (chatActivityEnterView.U <= 2 || TextUtils.isEmpty(getText().toString().trim())) {
                z3 = false;
            }
            chatActivityEnterView.k2(z3);
        }
        chatActivityEnterView.T = false;
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        xz1 xz1Var = this.g2.O3;
        if (xz1Var != null) {
            xz1Var.F();
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        g16 g16Var;
        ty1 ty1Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.g2;
        xz1 xz1Var = chatActivityEnterView.O3;
        if (xz1Var != null) {
            xz1Var.s();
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
            if (!z && (g16Var = chatActivityEnterView.v7) != null) {
                g16Var.v();
                chatActivityEnterView.v7 = null;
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
                K(primaryClip.getItemAt(0).getUri(), primaryClip.getDescription().getMimeType(0));
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        if (!chatActivityEnterView.t4 && chatActivityEnterView.q4 == null) {
            if (!chatActivityEnterView.A0 && !chatActivityEnterView.T0()) {
                kc1 kc1Var = this.f2;
                if (kc1Var == null) {
                    kc1Var = new kc1(this);
                    this.f2 = kc1Var;
                    kc1Var.h = new Runnable(this) {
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
                                    int i2 = ChatActivityEnterView.V7;
                                    chatActivityEnterView2.j2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = wz1Var.g2;
                                    chatActivityEnterView3.a4 = false;
                                    chatActivityEnterView3.p1();
                                    return;
                            }
                        }
                    };
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = bm.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                kc1Var.i = false;
                kc1Var.c = 0;
                kc1Var.a(rectF);
                return this.f2.b(motionEvent);
            } else if (chatActivityEnterView.U0() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Z1(0, false);
                    chatActivityEnterView.V0.r(false);
                    requestFocus();
                }
                if (bm.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                chatActivityEnterView.i2(i, 0, true, true);
                if (chatActivityEnterView.o4) {
                    chatActivityEnterView.a2(false, true, false, true);
                    chatActivityEnterView.a4 = true;
                    bm.h3(new Runnable(this) {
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
                                    int i2 = ChatActivityEnterView.V7;
                                    chatActivityEnterView2.j2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = wz1Var.g2;
                                    chatActivityEnterView3.a4 = false;
                                    chatActivityEnterView3.p1();
                                    return;
                            }
                        }
                    }, 200L);
                    return true;
                }
                chatActivityEnterView.p1();
                return true;
            } else {
                try {
                    return super.onTouchEvent(motionEvent);
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
        }
        return false;
    }

    @Override
    public final boolean requestFocus(int i, Rect rect) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        if (!chatActivityEnterView.A0 && !chatActivityEnterView.T0()) {
            return false;
        }
        return super.requestFocus(i, rect);
    }

    @Override
    public final boolean requestRectangleOnScreen(Rect rect) {
        rect.bottom = bm.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        oya oyaVar = this.g2.b2;
        if (oyaVar.getForeground() != null) {
            oyaVar.invalidateDrawable(oyaVar.getForeground());
        }
    }
}
