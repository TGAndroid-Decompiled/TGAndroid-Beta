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
public abstract class zy1 extends lu3 {
    public bb1 f2;
    public final ChatActivityEnterView g2;

    public zy1(ChatActivityEnterView chatActivityEnterView, Context context, trb trbVar) {
        super(context, trbVar);
        this.g2 = chatActivityEnterView;
    }

    @Override
    public final void E() {
        az1 az1Var = this.g2.O3;
        if (az1Var != null) {
            az1Var.B1();
        }
    }

    @Override
    public final void F() {
        az1 az1Var = this.g2.O3;
        if (az1Var != null) {
            az1Var.e();
        }
    }

    public final void J(Uri uri, String str) {
        boolean z;
        cv1 cv1Var = this.g2.E3;
        if (cv1Var != null && cv1Var.x()) {
            z = true;
        } else {
            z = false;
        }
        Utilities.e.c(new qn1(this, uri, hl.r0(MimeTypeMap.getSingleton().getExtensionFromMimeType(str), z), (byte) 12));
    }

    public final void K(File file, ArrayList arrayList) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        cv1 cv1Var = chatActivityEnterView.E3;
        if (cv1Var != null && cv1Var.getParentActivity() != null) {
            uq6 uq6Var = (uq6) arrayList.get(0);
            if (chatActivityEnterView.o3) {
                hl.u1(this);
                hl.e3(new xy1(this, arrayList, file, (byte) 0), 100L);
                return;
            }
            PhotoViewer.r0().T1(null, cv1Var, chatActivityEnterView.K4);
            PhotoViewer.r0().o1(arrayList, 0, 2, false, new yy1(this, uq6Var, file), chatActivityEnterView.E3);
        }
    }

    public final void L(bj4 bj4Var, boolean z, int i, int i2) {
        a77 threadMessage;
        a77 threadMessage2;
        ChatActivityEnterView chatActivityEnterView = this.g2;
        cv1 cv1Var = chatActivityEnterView.E3;
        z87 z87Var = chatActivityEnterView.M0;
        u8a u8aVar = null;
        if (z87Var != null) {
            z87Var.f(true);
            chatActivityEnterView.M0 = null;
        }
        ru1 ru1Var = chatActivityEnterView.K3;
        if (ru1Var != null && cv1Var != null && ru1Var.f) {
            cv1Var.tc();
            return;
        }
        ls5 ls5Var = (ls5) bj4Var.b;
        boolean hasMimeType = ls5Var.getDescription().hasMimeType("image/gif");
        k5 k5Var = chatActivityEnterView.S;
        if (hasMimeType) {
            Uri e = ls5Var.e();
            long j = chatActivityEnterView.F3;
            a77 a77Var = chatActivityEnterView.I3;
            threadMessage2 = chatActivityEnterView.getThreadMessage();
            ru1 ru1Var2 = chatActivityEnterView.K3;
            if (cv1Var != null) {
                u8aVar = cv1Var.W6();
            }
            kba.S(k5Var, null, null, e, null, "image/gif", j, a77Var, threadMessage2, null, ru1Var2, z, bj4Var, u8aVar);
        } else {
            Uri e2 = ls5Var.e();
            long j2 = chatActivityEnterView.F3;
            a77 a77Var2 = chatActivityEnterView.I3;
            threadMessage = chatActivityEnterView.getThreadMessage();
            if (cv1Var != null) {
                u8aVar = cv1Var.W6();
            }
            kba.X(k5Var, e2, j2, a77Var2, threadMessage, bj4Var, null, z, 0, u8aVar);
        }
        az1 az1Var = chatActivityEnterView.O3;
        if (az1Var != null) {
            az1Var.x(null, true, i, i2, 0L);
        }
    }

    @Override
    public final boolean dispatchKeyEvent(android.view.KeyEvent r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zy1.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    @Override
    public final trb getResourcesProvider() {
        return this.g2.K4;
    }

    @Override
    public final void o(ActionMode actionMode, Menu menu) {
        ChatActivityEnterView chatActivityEnterView = this.g2;
        cv1 cv1Var = chatActivityEnterView.E3;
        if (cv1Var != null) {
            cv1Var.extendActionMode(menu);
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
            int i = ChatActivityEnterView.X7;
            if (chatActivityEnterView.Q2 != null) {
                z = true;
            } else {
                z = false;
            }
            if (!z && !chatActivityEnterView.T7) {
                fv3.b(editorInfo, new String[]{"image/gif", "image/*", "image/jpg", "image/png", "image/webp"});
            } else {
                fv3.b(editorInfo, null);
            }
            return nue.a(onCreateInputConnection, editorInfo, new ce1(this, (byte) 13));
        } catch (Throwable th) {
            ed4.g(th, true);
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
        az1 az1Var = this.g2.O3;
        if (az1Var != null) {
            az1Var.J();
        }
    }

    @Override
    public final void onSelectionChanged(int i, int i2) {
        boolean z;
        jw5 jw5Var;
        wx1 wx1Var;
        super.onSelectionChanged(i, i2);
        ChatActivityEnterView chatActivityEnterView = this.g2;
        az1 az1Var = chatActivityEnterView.O3;
        if (az1Var != null) {
            az1Var.w();
        }
        ww1 ww1Var = chatActivityEnterView.R0;
        if (ww1Var != null) {
            if (chatActivityEnterView.E3 != null && (wx1Var = chatActivityEnterView.F0) != null && wx1Var.getSelectionEnd() != chatActivityEnterView.F0.getSelectionStart()) {
                z = true;
            } else {
                z = false;
            }
            if (ww1Var.x != z) {
                ww1Var.x = z;
                ww1Var.invalidate();
            }
            if (!z && (jw5Var = chatActivityEnterView.x7) != null) {
                jw5Var.v();
                chatActivityEnterView.x7 = null;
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
            if (!chatActivityEnterView.A0 && !chatActivityEnterView.T0()) {
                bb1 bb1Var = this.f2;
                if (bb1Var == null) {
                    bb1Var = new bb1(this);
                    this.f2 = bb1Var;
                    bb1Var.h = new Runnable(this) {
                        public final zy1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            zy1 zy1Var = this.b;
                            switch (b) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = zy1Var.g2;
                                    int i2 = ChatActivityEnterView.X7;
                                    chatActivityEnterView2.j2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = zy1Var.g2;
                                    chatActivityEnterView3.a4 = false;
                                    chatActivityEnterView3.p1();
                                    return;
                            }
                        }
                    };
                }
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                RectF rectF = hl.P;
                rectF.set(0.0f, 0.0f, measuredWidth, measuredHeight);
                bb1Var.i = false;
                bb1Var.c = 0;
                bb1Var.a(rectF);
                return this.f2.b(motionEvent);
            } else if (chatActivityEnterView.U0() && motionEvent.getAction() == 0) {
                if (chatActivityEnterView.G2 != 0) {
                    chatActivityEnterView.Z1(0, false);
                    chatActivityEnterView.V0.r(false);
                    requestFocus();
                }
                if (hl.D) {
                    i = 0;
                } else {
                    i = 2;
                }
                chatActivityEnterView.i2(i, 0, true, true);
                if (chatActivityEnterView.o4) {
                    chatActivityEnterView.a2(false, true, false, true);
                    chatActivityEnterView.a4 = true;
                    hl.e3(new Runnable(this) {
                        public final zy1 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run() {
                            byte b = r2;
                            zy1 zy1Var = this.b;
                            switch (b) {
                                case 0:
                                    ChatActivityEnterView chatActivityEnterView2 = zy1Var.g2;
                                    int i2 = ChatActivityEnterView.X7;
                                    chatActivityEnterView2.j2();
                                    return;
                                default:
                                    ChatActivityEnterView chatActivityEnterView3 = zy1Var.g2;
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
                    ed4.g(e, true);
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
        rect.bottom = hl.M(1000.0f) + rect.bottom;
        return super.requestRectangleOnScreen(rect);
    }

    @Override
    public void setOffsetY(float f) {
        super.setOffsetY(f);
        rqa rqaVar = this.g2.b2;
        if (rqaVar.getForeground() != null) {
            rqaVar.invalidateDrawable(rqaVar.getForeground());
        }
    }
}
