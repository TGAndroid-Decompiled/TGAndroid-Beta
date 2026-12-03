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
public abstract class yz1 extends zv3 {
    public zb1 f2;
    public final ChatActivityEnterView g2;

    public yz1(ChatActivityEnterView chatActivityEnterView, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.g2 = chatActivityEnterView;
    }

    @Override
    public final void F() {
        zz1 zz1Var = this.g2.O3;
        if (zz1Var != null) {
            zz1Var.B1();
        }
    }

    @Override
    public final void G() {
        zz1 zz1Var = this.g2.O3;
        if (zz1Var != null) {
            zz1Var.e();
        }
    }

    public final void K(Uri uri, String str) {
        boolean z;
        bw1 bw1Var = this.g2.E3;
        if (bw1Var != null && bw1Var.y()) {
            z = true;
        } else {
            z = false;
        }
        Utilities.e.c(new po1(this, uri, ol.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), z), (byte) 12));
    }

    public final void L(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        bw1 bw1Var = chatActivityEnterView.E3;
        if (bw1Var != null && bw1Var.getParentActivity() != null) {
            ks6 ks6Var = (ks6) arrayList.get(0);
            if (chatActivityEnterView.o3) {
                ol.u1(this);
                ol.e3(new wz1(this, arrayList, file, (byte) 0), 100L);
                return;
            }
            PhotoViewer.r0().T1(null, bw1Var, chatActivityEnterView.K4);
            PhotoViewer.r0().o1(arrayList, 0, 2, false, new xz1(this, ks6Var, file), chatActivityEnterView.E3);
        }
    }

    public final void M(bo4 bo4Var, boolean z, int i, int i2) {
        s87 threadMessage;
        s87 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        bw1 bw1Var = chatActivityEnterView.E3;
        sa7 sa7Var = chatActivityEnterView.M0;
        maa maaVar = null;
        if (sa7Var != null) {
            sa7Var.f(true);
            chatActivityEnterView.M0 = null;
        }
        qv1 qv1Var = chatActivityEnterView.K3;
        if (qv1Var != null && bw1Var != null && qv1Var.f) {
            bw1Var.uc();
            return;
        }
        bu5 bu5Var = (bu5) bo4Var.b;
        boolean hasMimeType = bu5Var.getDescription().hasMimeType("image/gif");
        k5 k5Var = chatActivityEnterView.S;
        if (hasMimeType) {
            Uri f = bu5Var.f();
            long j = chatActivityEnterView.F3;
            s87 s87Var = chatActivityEnterView.I3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            qv1 qv1Var2 = chatActivityEnterView.K3;
            if (bw1Var != null) {
                maaVar = bw1Var.X6();
            }
            cda.S(k5Var, null, null, f, null, "image/gif", j, s87Var, threadMessage2, null, qv1Var2, z, bo4Var, maaVar);
        } else {
            Uri f2 = bu5Var.f();
            long j2 = chatActivityEnterView.F3;
            s87 s87Var2 = chatActivityEnterView.I3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            if (bw1Var != null) {
                maaVar = bw1Var.X6();
            }
            cda.X(k5Var, f2, j2, s87Var2, threadMessage, bo4Var, null, z, 0, maaVar);
        }
        zz1 zz1Var = chatActivityEnterView.O3;
        if (zz1Var != null) {
            zz1Var.w(null, true, i, i2, 0L);
        }
    }

    @Override
    public final boolean dispatchKeyEvent(android.view.KeyEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yz1.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override
    public final rtb getResourcesProvider() {
        return this.g2.K4;
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        bw1 bw1Var = chatActivityEnterView.E3;
        if (bw1Var != null) {
            bw1Var.extendActionMode(menu);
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
            int i = ChatActivityEnterView.Y7;
            if (chatActivityEnterView.Q2 != null) {
                z = true;
            } else {
                z = false;
            }
            if (!z && !chatActivityEnterView.U7) {
                ww3.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            } else {
                ww3.b(editorInfo, null);
            }
            return owe.a(onCreateInputConnection, editorInfo, new re1(this, (byte) 14));
        } catch (Throwable th) {
            ue4.g(th, true);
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
        zz1 zz1Var = this.g2.O3;
        if (zz1Var != null) {
            zz1Var.I();
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        by5 by5Var;
        vy1 vy1Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.g2;
        zz1 zz1Var = chatActivityEnterView.O3;
        if (zz1Var != null) {
            zz1Var.t();
        }
        vx1 vx1Var = chatActivityEnterView.R0;
        if (vx1Var != null) {
            if (chatActivityEnterView.E3 != null && (vy1Var = chatActivityEnterView.F0) != null && vy1Var.getSelectionEnd() != chatActivityEnterView.F0.getSelectionStart()) {
                z = true;
            } else {
                z = false;
            }
            if (vx1Var.x != z) {
                vx1Var.x = z;
                vx1Var.invalidate();
            }
            if (!z && (by5Var = chatActivityEnterView.y7) != null) {
                by5Var.v();
                chatActivityEnterView.y7 = null;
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
                zb1 zb1Var = this.f2;
                if (zb1Var == null) {
                    zb1Var = new zb1(this);
                    this.f2 = zb1Var;
                    zb1Var.h = new Runnable(this) {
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
                                    ChatActivityEnterView chatActivityEnterView2 = yz1Var.g2;
                                    int i2 = ChatActivityEnterView.Y7;
                                    chatActivityEnterView2.j2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = yz1Var.g2;
                                    chatActivityEnterView3.a4 = false;
                                    chatActivityEnterView3.p1();
                                    return;
                            }
                        }
                    };
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = ol.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                zb1Var.i = false;
                zb1Var.c = 0;
                zb1Var.a(rectF);
                return this.f2.b(motionEvent);
            } else if (chatActivityEnterView.U0() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Z1(0, false);
                    chatActivityEnterView.V0.r(false);
                    requestFocus();
                }
                if (ol.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                chatActivityEnterView.i2(i, 0, true, true);
                if (chatActivityEnterView.o4) {
                    chatActivityEnterView.a2(false, true, false, true);
                    chatActivityEnterView.a4 = true;
                    ol.e3(new Runnable(this) {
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
                                    ChatActivityEnterView chatActivityEnterView2 = yz1Var.g2;
                                    int i2 = ChatActivityEnterView.Y7;
                                    chatActivityEnterView2.j2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = yz1Var.g2;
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
                    ue4.g(e, true);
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
        rect.bottom = ol.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        osa osaVar = this.g2.b2;
        if (osaVar.getForeground() != null) {
            osaVar.invalidateDrawable(osaVar.getForeground());
        }
    }
}
