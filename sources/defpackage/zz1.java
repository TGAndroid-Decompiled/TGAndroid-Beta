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
public abstract class zz1 extends aw3 {
    public ac1 f2;
    public final ChatActivityEnterView g2;

    public zz1(ChatActivityEnterView chatActivityEnterView, Context context, stb stbVar) {
        super(context, stbVar);
        this.g2 = chatActivityEnterView;
    }

    @Override
    public final void F() {
        a02 a02Var = this.g2.O3;
        if (a02Var != null) {
            a02Var.B1();
        }
    }

    @Override
    public final void G() {
        a02 a02Var = this.g2.O3;
        if (a02Var != null) {
            a02Var.e();
        }
    }

    public final void K(Uri uri, String str) {
        boolean z;
        cw1 cw1Var = this.g2.E3;
        if (cw1Var != null && cw1Var.y()) {
            z = true;
        } else {
            z = false;
        }
        Utilities.e.b(new ko1(this, uri, pl.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), z), (byte) 12));
    }

    public final void L(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        cw1 cw1Var = chatActivityEnterView.E3;
        if (cw1Var != null && cw1Var.getParentActivity() != null) {
            ms6 ms6Var = (ms6) arrayList.get(0);
            if (chatActivityEnterView.o3) {
                pl.v1(this);
                pl.f3(new xz1(this, arrayList, file, (byte) 0), 100L);
                return;
            }
            PhotoViewer.r0().T1(null, cw1Var, chatActivityEnterView.K4);
            PhotoViewer.r0().o1(arrayList, 0, 2, false, new yz1(this, ms6Var, file), chatActivityEnterView.E3);
        }
    }

    public final void M(do4 do4Var, boolean z, int i, int i2) {
        u87 threadMessage;
        u87 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        cw1 cw1Var = chatActivityEnterView.E3;
        ua7 ua7Var = chatActivityEnterView.M0;
        naa naaVar = null;
        if (ua7Var != null) {
            ua7Var.f(true);
            chatActivityEnterView.M0 = null;
        }
        rv1 rv1Var = chatActivityEnterView.K3;
        if (rv1Var != null && cw1Var != null && rv1Var.f) {
            cw1Var.tc();
            return;
        }
        du5 du5Var = (du5) do4Var.b;
        boolean hasMimeType = du5Var.getDescription().hasMimeType("image/gif");
        k5 k5Var = chatActivityEnterView.S;
        if (hasMimeType) {
            Uri f = du5Var.f();
            long j = chatActivityEnterView.F3;
            u87 u87Var = chatActivityEnterView.I3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            rv1 rv1Var2 = chatActivityEnterView.K3;
            if (cw1Var != null) {
                naaVar = cw1Var.X6();
            }
            dda.S(k5Var, null, null, f, null, "image/gif", j, u87Var, threadMessage2, null, rv1Var2, z, do4Var, naaVar);
        } else {
            Uri f2 = du5Var.f();
            long j2 = chatActivityEnterView.F3;
            u87 u87Var2 = chatActivityEnterView.I3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            if (cw1Var != null) {
                naaVar = cw1Var.X6();
            }
            dda.X(k5Var, f2, j2, u87Var2, threadMessage, do4Var, null, z, 0, naaVar);
        }
        a02 a02Var = chatActivityEnterView.O3;
        if (a02Var != null) {
            a02Var.w(null, true, i, i2, 0L);
        }
    }

    @Override
    public final boolean dispatchKeyEvent(android.view.KeyEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zz1.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override
    public final stb getResourcesProvider() {
        return this.g2.K4;
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        cw1 cw1Var = chatActivityEnterView.E3;
        if (cw1Var != null) {
            cw1Var.extendActionMode(menu);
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
                xw3.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            } else {
                xw3.b(editorInfo, null);
            }
            return owe.a(onCreateInputConnection, editorInfo, new se1(this, (byte) 14));
        } catch (Throwable th) {
            ve4.g(th, true);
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
        a02 a02Var = this.g2.O3;
        if (a02Var != null) {
            a02Var.I();
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        dy5 dy5Var;
        wy1 wy1Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.g2;
        a02 a02Var = chatActivityEnterView.O3;
        if (a02Var != null) {
            a02Var.t();
        }
        wx1 wx1Var = chatActivityEnterView.R0;
        if (wx1Var != null) {
            if (chatActivityEnterView.E3 != null && (wy1Var = chatActivityEnterView.F0) != null && wy1Var.getSelectionEnd() != chatActivityEnterView.F0.getSelectionStart()) {
                z = true;
            } else {
                z = false;
            }
            if (wx1Var.x != z) {
                wx1Var.x = z;
                wx1Var.invalidate();
            }
            if (!z && (dy5Var = chatActivityEnterView.y7) != null) {
                dy5Var.v();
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
                        public final zz1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            zz1 zz1Var = this.b;
                            switch (b) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = zz1Var.g2;
                                    int i2 = ChatActivityEnterView.Y7;
                                    chatActivityEnterView2.i2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = zz1Var.g2;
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
                        public final zz1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            zz1 zz1Var = this.b;
                            switch (b) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = zz1Var.g2;
                                    int i2 = ChatActivityEnterView.Y7;
                                    chatActivityEnterView2.i2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = zz1Var.g2;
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
                    ve4.g(e, true);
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
        psa psaVar = this.g2.b2;
        if (psaVar.getForeground() != null) {
            psaVar.invalidateDrawable(psaVar.getForeground());
        }
    }
}
