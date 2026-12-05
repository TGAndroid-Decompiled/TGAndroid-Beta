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
public abstract class yz1 extends bw3 {
    public ac1 f2;
    public final ChatActivityEnterView g2;

    public yz1(ChatActivityEnterView chatActivityEnterView, Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.g2 = chatActivityEnterView;
    }

    @Override
    public final void F() {
        zz1 zz1Var = this.g2.O3;
        if (zz1Var != null) {
            zz1Var.y1();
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
        Utilities.e.b(new no1(this, uri, pl.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), z), (byte) 12));
    }

    public final void L(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        bw1 bw1Var = chatActivityEnterView.E3;
        if (bw1Var != null && bw1Var.getParentActivity() != null) {
            ws6 ws6Var = (ws6) arrayList.get(0);
            if (chatActivityEnterView.o3) {
                pl.v1(this);
                pl.f3(new wz1(this, arrayList, file, (byte) 0), 100L);
                return;
            }
            PhotoViewer.r0().T1(null, bw1Var, chatActivityEnterView.K4);
            PhotoViewer.r0().o1(arrayList, 0, 2, false, new xz1(this, ws6Var, file), chatActivityEnterView.E3);
        }
    }

    public final void M(yi4 yi4Var, boolean z, int i, int i2) {
        e97 threadMessage;
        e97 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        bw1 bw1Var = chatActivityEnterView.E3;
        eb7 eb7Var = chatActivityEnterView.M0;
        vba vbaVar = null;
        if (eb7Var != null) {
            eb7Var.f(true);
            chatActivityEnterView.M0 = null;
        }
        qv1 qv1Var = chatActivityEnterView.K3;
        if (qv1Var != null && bw1Var != null && qv1Var.f) {
            bw1Var.uc();
            return;
        }
        ku5 ku5Var = (ku5) yi4Var.b;
        boolean hasMimeType = ku5Var.getDescription().hasMimeType("image/gif");
        k5 k5Var = chatActivityEnterView.S;
        if (hasMimeType) {
            Uri e = ku5Var.e();
            long j = chatActivityEnterView.F3;
            e97 e97Var = chatActivityEnterView.I3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            qv1 qv1Var2 = chatActivityEnterView.K3;
            if (bw1Var != null) {
                vbaVar = bw1Var.X6();
            }
            kea.S(k5Var, null, null, e, null, "image/gif", j, e97Var, threadMessage2, null, qv1Var2, z, yi4Var, vbaVar);
        } else {
            Uri e2 = ku5Var.e();
            long j2 = chatActivityEnterView.F3;
            e97 e97Var2 = chatActivityEnterView.I3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            if (bw1Var != null) {
                vbaVar = bw1Var.X6();
            }
            kea.X(k5Var, e2, j2, e97Var2, threadMessage, yi4Var, null, z, 0, vbaVar);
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
    public final hvb getResourcesProvider() {
        return this.g2.K4;
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        bw1 bw1Var = chatActivityEnterView.E3;
        if (bw1Var != null) {
            bw1Var.extendActionMode(menu);
        } else {
            chatActivityEnterView.E0(menu);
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
                yw3.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            } else {
                yw3.b(editorInfo, null);
            }
            return fye.a(onCreateInputConnection, editorInfo, new se1(this, (byte) 14));
        } catch (Throwable th) {
            ef4.g(th, true);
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
            chatActivityEnterView.c2(z2);
            if (chatActivityEnterView.U <= 2 || TextUtils.isEmpty(getText().toString().trim())) {
                z3 = false;
            }
            chatActivityEnterView.j2(z3);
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
        ny5 ny5Var;
        vy1 vy1Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.g2;
        zz1 zz1Var = chatActivityEnterView.O3;
        if (zz1Var != null) {
            zz1Var.v();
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
            if (!z && (ny5Var = chatActivityEnterView.y7) != null) {
                ny5Var.v();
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
            if (!chatActivityEnterView.A0 && !chatActivityEnterView.S0()) {
                ac1 ac1Var = this.f2;
                if (ac1Var == null) {
                    ac1Var = new ac1(this);
                    this.f2 = ac1Var;
                    ac1Var.h = new Runnable(this) {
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
                                    chatActivityEnterView2.i2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = yz1Var.g2;
                                    chatActivityEnterView3.a4 = false;
                                    chatActivityEnterView3.o1();
                                    return;
                            }
                        }
                    };
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = pl.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                ac1Var.i = false;
                ac1Var.c = 0;
                ac1Var.a(rectF);
                return this.f2.b(motionEvent);
            } else if (chatActivityEnterView.T0() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Y1(0, false);
                    chatActivityEnterView.V0.r(false);
                    requestFocus();
                }
                if (pl.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                chatActivityEnterView.h2(i, 0, true, true);
                if (chatActivityEnterView.o4) {
                    chatActivityEnterView.Z1(false, true, false, true);
                    chatActivityEnterView.a4 = true;
                    pl.f3(new Runnable(this) {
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
                                    chatActivityEnterView2.i2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = yz1Var.g2;
                                    chatActivityEnterView3.a4 = false;
                                    chatActivityEnterView3.o1();
                                    return;
                            }
                        }
                    }, 200L);
                    return true;
                }
                chatActivityEnterView.o1();
                return true;
            } else {
                try {
                    return super.onTouchEvent(motionEvent);
                } catch (Exception e) {
                    ef4.g(e, true);
                }
            }
        }
        return false;
    }

    @Override
    public final boolean requestFocus(int i, Rect rect) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        if (!chatActivityEnterView.A0 && !chatActivityEnterView.S0()) {
            return false;
        }
        return super.requestFocus(i, rect);
    }

    @Override
    public final boolean requestRectangleOnScreen(Rect rect) {
        rect.bottom = pl.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        bua buaVar = this.g2.b2;
        if (buaVar.getForeground() != null) {
            buaVar.invalidateDrawable(buaVar.getForeground());
        }
    }
}
