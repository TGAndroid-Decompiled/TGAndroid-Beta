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
public abstract class x12 extends r04 {
    public be1 i2;
    public final ChatActivityEnterView j2;

    public x12(ChatActivityEnterView chatActivityEnterView, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.j2 = chatActivityEnterView;
    }

    @Override
    public final void F() {
        y12 y12Var = this.j2.R3;
        if (y12Var != null) {
            y12Var.k1();
        }
    }

    @Override
    public final void G() {
        y12 y12Var = this.j2.R3;
        if (y12Var != null) {
            y12Var.c();
        }
    }

    public final void K(Uri uri, String str) {
        boolean z;
        wx1 wx1Var = this.j2.H3;
        if (wx1Var != null && wx1Var.B()) {
            z = true;
        } else {
            z = false;
        }
        Utilities.e.b(new hr1(this, uri, cn.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), z), (byte) 9));
    }

    public final void L(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        wx1 wx1Var = chatActivityEnterView.H3;
        if (wx1Var != null && wx1Var.getParentActivity() != null) {
            l17 l17Var = (l17) arrayList.get(0);
            if (chatActivityEnterView.r3) {
                cn.x1(this);
                cn.h3(new v12(this, arrayList, file, (byte) 0), 100L);
                return;
            }
            PhotoViewer.r0().U1(null, wx1Var, chatActivityEnterView.N4);
            PhotoViewer.r0().p1(arrayList, 0, 2, false, new w12(this, l17Var, file), chatActivityEnterView.H3);
        }
    }

    public final void M(mo4 mo4Var, boolean z, int i, int i2) {
        qh7 threadMessage;
        qh7 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.j2;
        wx1 wx1Var = chatActivityEnterView.H3;
        qj7 qj7Var = chatActivityEnterView.P0;
        pma pmaVar = null;
        if (qj7Var != null) {
            qj7Var.f(true);
            chatActivityEnterView.P0 = null;
        }
        lx1 lx1Var = chatActivityEnterView.N3;
        if (lx1Var != null && wx1Var != null && lx1Var.f) {
            wx1Var.Gc();
            return;
        }
        s26 s26Var = (s26) mo4Var.b;
        boolean hasMimeType = s26Var.getDescription().hasMimeType("image/gif");
        k5 k5Var = chatActivityEnterView.V;
        if (hasMimeType) {
            Uri b = s26Var.b();
            long j = chatActivityEnterView.I3;
            qh7 qh7Var = chatActivityEnterView.L3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            lx1 lx1Var2 = chatActivityEnterView.N3;
            if (wx1Var != null) {
                pmaVar = wx1Var.e7();
            }
            epa.S(k5Var, null, null, b, null, "image/gif", j, qh7Var, threadMessage2, null, lx1Var2, z, mo4Var, pmaVar);
        } else {
            Uri b2 = s26Var.b();
            long j2 = chatActivityEnterView.I3;
            qh7 qh7Var2 = chatActivityEnterView.L3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            if (wx1Var != null) {
                pmaVar = wx1Var.e7();
            }
            epa.X(k5Var, b2, j2, qh7Var2, threadMessage, mo4Var, null, z, 0, pmaVar);
        }
        y12 y12Var = chatActivityEnterView.R3;
        if (y12Var != null) {
            y12Var.p(null, true, i, i2, 0L);
        }
    }

    @Override
    public final boolean dispatchKeyEvent(android.view.KeyEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.x12.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override
    public final z6c getResourcesProvider() {
        return this.j2.N4;
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.j2;
        wx1 wx1Var = chatActivityEnterView.H3;
        if (wx1Var != null) {
            wx1Var.extendActionMode(menu);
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
                t14.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            } else {
                t14.b(editorInfo, null);
            }
            return wcf.a(onCreateInputConnection, editorInfo, new ye1(this, (byte) 15));
        } catch (Throwable th) {
            rk4.g(th, true);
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
        y12 y12Var = this.j2.R3;
        if (y12Var != null) {
            y12Var.C();
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        d76 d76Var;
        u02 u02Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.j2;
        y12 y12Var = chatActivityEnterView.R3;
        if (y12Var != null) {
            y12Var.n();
        }
        tz1 tz1Var = chatActivityEnterView.U0;
        if (tz1Var != null) {
            if (chatActivityEnterView.H3 != null && (u02Var = chatActivityEnterView.I0) != null && u02Var.getSelectionEnd() != chatActivityEnterView.I0.getSelectionStart()) {
                z = true;
            } else {
                z = false;
            }
            if (tz1Var.x != z) {
                tz1Var.x = z;
                tz1Var.invalidate();
            }
            if (!z && (d76Var = chatActivityEnterView.Q8) != null) {
                d76Var.v();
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
                be1 be1Var = this.i2;
                if (be1Var == null) {
                    be1Var = new be1(this);
                    this.i2 = be1Var;
                    be1Var.h = new Runnable(this) {
                        public final x12 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            x12 x12Var = this.b;
                            switch (b) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = x12Var.j2;
                                    float f = ChatActivityEnterView.s9;
                                    chatActivityEnterView2.p2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = x12Var.j2;
                                    chatActivityEnterView3.d4 = false;
                                    chatActivityEnterView3.v1();
                                    return;
                            }
                        }
                    };
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = cn.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                be1Var.i = false;
                be1Var.c = 0;
                be1Var.a(rectF);
                return this.i2.b(motionEvent);
            } else if (chatActivityEnterView.Z0() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.J2 != 0) {
                    chatActivityEnterView.f2(0, false);
                    chatActivityEnterView.Y0.r(false);
                    requestFocus();
                }
                if (cn.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                chatActivityEnterView.o2(i, 0, true, true);
                if (chatActivityEnterView.r4) {
                    chatActivityEnterView.g2(false, true, false, true);
                    chatActivityEnterView.d4 = true;
                    cn.h3(new Runnable(this) {
                        public final x12 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            x12 x12Var = this.b;
                            switch (b) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = x12Var.j2;
                                    float f = ChatActivityEnterView.s9;
                                    chatActivityEnterView2.p2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = x12Var.j2;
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
                    rk4.g(e, true);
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
        rect.bottom = cn.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        j5b j5bVar = this.j2.e2;
        if (j5bVar.getForeground() != null) {
            j5bVar.invalidateDrawable(j5bVar.getForeground());
        }
    }
}
