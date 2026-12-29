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
public abstract class yz1 extends ox3 {
    public qc1 i2;
    public final ChatActivityEnterView j2;

    public yz1(ChatActivityEnterView chatActivityEnterView, Context context, ule uleVar) {
        super(context, uleVar);
        this.j2 = chatActivityEnterView;
    }

    @Override
    public final void F() {
        zz1 zz1Var = this.j2.R3;
        if (zz1Var != null) {
            zz1Var.O0();
        }
    }

    @Override
    public final void G() {
        zz1 zz1Var = this.j2.R3;
        if (zz1Var != null) {
            zz1Var.b();
        }
    }

    public final void K(Uri uri, String str) {
        boolean z;
        yv1 yv1Var = this.j2.H3;
        if (yv1Var != null && yv1Var.C()) {
            z = true;
        } else {
            z = false;
        }
        Utilities.e.b(new ip1(this, uri, nm.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), z), (byte) 10));
    }

    public final void L(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        yv1 yv1Var = chatActivityEnterView.H3;
        if (yv1Var != null && yv1Var.getParentActivity() != null) {
            bw6 bw6Var = (bw6) arrayList.get(0);
            if (chatActivityEnterView.r3) {
                nm.x1(this);
                nm.i3(new wz1(this, arrayList, file, (byte) 0), 100L);
                return;
            }
            PhotoViewer.s0().U1(null, yv1Var, chatActivityEnterView.N4);
            PhotoViewer.s0().p1(arrayList, 0, 2, false, new xz1(this, bw6Var, file), chatActivityEnterView.H3);
        }
    }

    public final void M(nk4 nk4Var, boolean z, int i, int i2) {
        dc7 threadMessage;
        dc7 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        yv1 yv1Var = chatActivityEnterView.H3;
        be7 be7Var = chatActivityEnterView.P0;
        zea zeaVar = null;
        if (be7Var != null) {
            be7Var.f(true);
            chatActivityEnterView.P0 = null;
        }
        pv1 pv1Var = chatActivityEnterView.N3;
        if (pv1Var != null && yv1Var != null && pv1Var.f) {
            yv1Var.Lc();
            return;
        }
        ax5 ax5Var = (ax5) nk4Var.a;
        boolean hasMimeType = ax5Var.getDescription().hasMimeType("image/gif");
        j5 j5Var = chatActivityEnterView.V;
        if (hasMimeType) {
            Uri a = ax5Var.a();
            long j = chatActivityEnterView.I3;
            dc7 dc7Var = chatActivityEnterView.L3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            pv1 pv1Var2 = chatActivityEnterView.N3;
            if (yv1Var != null) {
                zeaVar = yv1Var.h7();
            }
            oha.S(j5Var, null, null, a, null, "image/gif", j, dc7Var, threadMessage2, null, pv1Var2, z, nk4Var, zeaVar);
        } else {
            Uri a2 = ax5Var.a();
            long j2 = chatActivityEnterView.I3;
            dc7 dc7Var2 = chatActivityEnterView.L3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            if (yv1Var != null) {
                zeaVar = yv1Var.h7();
            }
            oha.X(j5Var, a2, j2, dc7Var2, threadMessage, nk4Var, null, z, 0, zeaVar);
        }
        zz1 zz1Var = chatActivityEnterView.R3;
        if (zz1Var != null) {
            zz1Var.o(null, true, i, i2, 0L);
        }
    }

    @Override
    public final boolean dispatchKeyEvent(android.view.KeyEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz1.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override
    public final ule getResourcesProvider() {
        return this.j2.N4;
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        yv1 yv1Var = chatActivityEnterView.H3;
        if (yv1Var != null) {
            yv1Var.extendActionMode(menu);
        } else {
            chatActivityEnterView.H0(menu);
        }
    }

    @Override
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        boolean z;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        InputConnection onCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (onCreateInputConnection == null) {
            return null;
        }
        try {
            float f = ChatActivityEnterView.s9;
            if (chatActivityEnterView.T2 != null) {
                z = true;
            } else {
                z = false;
            }
            if (!z && !chatActivityEnterView.o9) {
                py3.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            } else {
                py3.b(editorInfo, null);
            }
            return bsh.a(onCreateInputConnection, editorInfo, new md1(this, (byte) 15));
        } catch (Throwable th) {
            ug4.g(th, true);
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
        ChatActivityEnterView chatActivityEnterView = this.j2;
        chatActivityEnterView.W = z;
        super.onMeasure(i, i2);
        if (chatActivityEnterView.W) {
            int lineCount = getLineCount();
            chatActivityEnterView.a0 = lineCount;
            if (lineCount > 2 && !TextUtils.isEmpty(getText().toString().trim())) {
                z2 = true;
            } else {
                z2 = false;
            }
            chatActivityEnterView.j2(z2);
            if (chatActivityEnterView.a0 <= 2 || TextUtils.isEmpty(getText().toString().trim())) {
                z3 = false;
            }
            chatActivityEnterView.q2(z3);
        }
        chatActivityEnterView.W = false;
    }

    @Override
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        zz1 zz1Var = this.j2.R3;
        if (zz1Var != null) {
            zz1Var.B();
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        h16 h16Var;
        vy1 vy1Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.j2;
        zz1 zz1Var = chatActivityEnterView.R3;
        if (zz1Var != null) {
            zz1Var.m();
        }
        vx1 vx1Var = chatActivityEnterView.U0;
        if (vx1Var != null) {
            if (chatActivityEnterView.H3 != null && (vy1Var = chatActivityEnterView.I0) != null && vy1Var.getSelectionEnd() != chatActivityEnterView.I0.getSelectionStart()) {
                z = true;
            } else {
                z = false;
            }
            if (vx1Var.x != z) {
                vx1Var.x = z;
                vx1Var.invalidate();
            }
            if (!z && (h16Var = chatActivityEnterView.Q8) != null) {
                h16Var.v();
                chatActivityEnterView.Q8 = null;
            }
        }
    }

    @Override
    public boolean onTextContextMenuItem(int i) {
        if (i == 16908322) {
            ChatActivityEnterView chatActivityEnterView = this.j2;
            chatActivityEnterView.P2 = true;
            ClipData primaryClip = ((ClipboardManager) getContext().getSystemService("clipboard")).getPrimaryClip();
            if (primaryClip != null && primaryClip.getItemCount() == 1 && primaryClip.getDescription().hasMimeType("image/*") && chatActivityEnterView.T2 == null) {
                K(primaryClip.getItemAt(0).getUri(), primaryClip.getDescription().getMimeType(0));
            }
        }
        return super.onTextContextMenuItem(i);
    }

    @Override
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        if (!chatActivityEnterView.w4 && chatActivityEnterView.t4 == null) {
            if (!chatActivityEnterView.D0 && !chatActivityEnterView.Y0()) {
                qc1 qc1Var = this.i2;
                if (qc1Var == null) {
                    qc1Var = new qc1(this);
                    this.i2 = qc1Var;
                    qc1Var.h = new Runnable(this) {
                        public final yz1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            yz1 yz1Var = this.b;
                            switch (b) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = yz1Var.j2;
                                    float f = ChatActivityEnterView.s9;
                                    chatActivityEnterView2.p2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = yz1Var.j2;
                                    chatActivityEnterView3.d4 = false;
                                    chatActivityEnterView3.v1();
                                    return;
                            }
                        }
                    };
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = nm.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                qc1Var.i = false;
                qc1Var.c = 0;
                qc1Var.a(rectF);
                return this.i2.b(motionEvent);
            } else if (chatActivityEnterView.Z0() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.J2 != 0) {
                    chatActivityEnterView.f2(0, false);
                    chatActivityEnterView.Y0.r(false);
                    requestFocus();
                }
                if (nm.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                chatActivityEnterView.o2(i, 0, true, true);
                if (chatActivityEnterView.r4) {
                    chatActivityEnterView.g2(false, true, false, true);
                    chatActivityEnterView.d4 = true;
                    nm.i3(new Runnable(this) {
                        public final yz1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            yz1 yz1Var = this.b;
                            switch (b) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = yz1Var.j2;
                                    float f = ChatActivityEnterView.s9;
                                    chatActivityEnterView2.p2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = yz1Var.j2;
                                    chatActivityEnterView3.d4 = false;
                                    chatActivityEnterView3.v1();
                                    return;
                            }
                        }
                    }, 200L);
                    return true;
                }
                chatActivityEnterView.v1();
                return true;
            } else {
                try {
                    return super.onTouchEvent(motionEvent);
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
        }
        return false;
    }

    @Override
    public final boolean requestFocus(int i, Rect rect) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        if (!chatActivityEnterView.D0 && !chatActivityEnterView.Y0()) {
            return false;
        }
        return super.requestFocus(i, rect);
    }

    @Override
    public final boolean requestRectangleOnScreen(Rect rect) {
        rect.bottom = nm.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        uwa uwaVar = this.j2.e2;
        if (uwaVar.getForeground() != null) {
            uwaVar.invalidateDrawable(uwaVar.getForeground());
        }
    }
}
