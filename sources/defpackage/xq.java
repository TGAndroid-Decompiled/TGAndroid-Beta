package defpackage;

import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.List;
public final class xq implements Window.Callback {
    public final Window.Callback a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final cr e;

    public xq(cr crVar, Window.Callback callback) {
        this.e = crVar;
        if (callback != null) {
            this.a = callback;
        } else {
            to6.k("Window callback may not be null");
            throw null;
        }
    }

    public final void a(Window.Callback callback) {
        try {
            this.b = true;
            callback.onContentChanged();
        } finally {
            this.b = false;
        }
    }

    public final boolean b(int i, Menu menu) {
        return this.a.onMenuOpened(i, menu);
    }

    public final void c(int i, Menu menu) {
        this.a.onPanelClosed(i, menu);
    }

    public final void d(List list, Menu menu, int i) {
        hod.a(this.a, list, menu, i);
    }

    @Override
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z = this.c;
        Window.Callback callback = this.a;
        if (z) {
            return callback.dispatchKeyEvent(keyEvent);
        }
        if (!this.e.i(keyEvent) && !callback.dispatchKeyEvent(keyEvent)) {
            return false;
        }
        return true;
    }

    @Override
    public final boolean dispatchKeyShortcutEvent(android.view.KeyEvent r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xq.dispatchKeyShortcutEvent(android.view.KeyEvent):boolean");
    }

    @Override
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.a.dispatchTouchEvent(motionEvent);
    }

    @Override
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.a.dispatchTrackballEvent(motionEvent);
    }

    @Override
    public final void onActionModeFinished(ActionMode actionMode) {
        this.a.onActionModeFinished(actionMode);
    }

    @Override
    public final void onActionModeStarted(ActionMode actionMode) {
        this.a.onActionModeStarted(actionMode);
    }

    @Override
    public final void onAttachedToWindow() {
        this.a.onAttachedToWindow();
    }

    @Override
    public final void onContentChanged() {
        if (this.b) {
            this.a.onContentChanged();
        }
    }

    @Override
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i == 0 && !(menu instanceof bf7)) {
            return false;
        }
        return this.a.onCreatePanelMenu(i, menu);
    }

    @Override
    public final View onCreatePanelView(int i) {
        return this.a.onCreatePanelView(i);
    }

    @Override
    public final void onDetachedFromWindow() {
        this.a.onDetachedFromWindow();
    }

    @Override
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.a.onMenuItemSelected(i, menuItem);
    }

    @Override
    public final boolean onMenuOpened(int i, Menu menu) {
        lod q;
        b(i, menu);
        if (i == 108 && (q = this.e.q()) != null) {
            ArrayList arrayList = q.m;
            if (true != q.l) {
                q.l = true;
                if (arrayList.size() > 0) {
                    arrayList.get(0).getClass();
                    qac.n();
                    return false;
                }
            }
        }
        return true;
    }

    @Override
    public final void onPanelClosed(int i, Menu menu) {
        if (this.d) {
            this.a.onPanelClosed(i, menu);
            return;
        }
        c(i, menu);
        cr crVar = this.e;
        if (i == 108) {
            lod q = crVar.q();
            if (q != null) {
                ArrayList arrayList = q.m;
                if (q.l) {
                    q.l = false;
                    if (arrayList.size() > 0) {
                        arrayList.get(0).getClass();
                        qac.n();
                    }
                }
            }
        } else if (i == 0) {
            br p = crVar.p(i);
            if (p.m) {
                crVar.h(p, false);
            }
        }
    }

    @Override
    public final void onPointerCaptureChanged(boolean z) {
        iod.a(this.a, z);
    }

    @Override
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        bf7 bf7Var;
        if (menu instanceof bf7) {
            bf7Var = (bf7) menu;
        } else {
            bf7Var = null;
        }
        if (i == 0 && bf7Var == null) {
            return false;
        }
        if (bf7Var != null) {
            bf7Var.x = true;
        }
        boolean onPreparePanel = this.a.onPreparePanel(i, view, menu);
        if (bf7Var != null) {
            bf7Var.x = false;
        }
        return onPreparePanel;
    }

    @Override
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        bf7 bf7Var = this.e.p(0).h;
        if (bf7Var != null) {
            d(list, bf7Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return god.a(this.a, searchEvent);
    }

    @Override
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.a.onWindowAttributesChanged(layoutParams);
    }

    @Override
    public final void onWindowFocusChanged(boolean z) {
        this.a.onWindowFocusChanged(z);
    }

    @Override
    public final android.view.ActionMode onWindowStartingActionMode(android.view.ActionMode.Callback r9, int r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xq.onWindowStartingActionMode(android.view.ActionMode$Callback, int):android.view.ActionMode");
    }

    @Override
    public final boolean onSearchRequested() {
        return this.a.onSearchRequested();
    }

    @Override
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
