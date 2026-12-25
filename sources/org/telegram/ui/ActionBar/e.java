package org.telegram.ui.ActionBar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.accessibility.AccessibilityManager;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;
public abstract class e {
    protected a actionBar;
    protected Bundle arguments;
    private int bottomInset;
    private q41 bulletinDelegate;
    protected boolean finishing;
    protected boolean fragmentBeginToShow;
    public View fragmentView;
    private Runnable fullyVisibleListener;
    protected boolean inBubbleMode;
    protected boolean inMenuMode;
    protected boolean inPreviewMode;
    public boolean isFinished;
    private boolean isFullyVisible;
    private ViewGroup listViewForSimpleGlass;
    protected View navigationBarFadeView;
    protected Dialog parentDialog;
    protected dx5 parentLayout;
    private xi0 previewDelegate;
    private boolean removingFromStack;
    protected z6c resourceProvider;
    public ArrayList<vi0> sheetsStack;
    protected v3b simpleActionBar;
    private h4b simpleButtonMenuHost;
    private zi0 simpleGlass;
    private e4b simpleMenuOverlay;
    private e simpleMenuOverlayHost;
    public Dialog visibleDialog;
    protected int currentAccount = yuc.w0;
    protected boolean hasOwnBackground = false;
    protected boolean isPaused = true;
    protected boolean inTransitionAnimation = false;
    protected final ia5 glassEngine = new ia5();
    private final z6c themedColors = new af(this, (byte) 1);
    protected x26 mSystemInsets = x26.e;
    protected int classGuid = ConnectionsManager.generateClassGuid();

    public e(Bundle bundle) {
        this.arguments = bundle;
        setBulletinDelegate(new ui0(this, (byte) 0));
    }

    public static boolean hasFullyVisibleSheets(e eVar) {
        r94 v;
        if (eVar != null) {
            if (!eVar.hasShownFullyVisibleSheet()) {
                if ((eVar.getParentLayout() instanceof ActionBarLayout) && (v = ((ActionBarLayout) eVar.getParentLayout()).v()) != null && v.hasShownFullyVisibleSheet()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public static boolean hasSheets(e eVar) {
        r94 v;
        if (eVar != null) {
            if (!eVar.hasShownSheet()) {
                if ((eVar.getParentLayout() instanceof ActionBarLayout) && (v = ((ActionBarLayout) eVar.getParentLayout()).v()) != null && v.hasShownSheet()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public void addSheet(vi0 vi0Var) {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        nvb lastStoryViewer = getLastStoryViewer();
        if (lastStoryViewer != null) {
            lastStoryViewer.z0 = vi0Var;
            vi0Var.m(new tl8(lastStoryViewer, (byte) 3));
        }
        this.sheetsStack.add(vi0Var);
        updateSheetsVisibility();
    }

    public boolean allowFinishFragmentInsteadOfRemoveFromStack() {
        return true;
    }

    public boolean allowPresentFragment() {
        return true;
    }

    public void attachSheets(b bVar) {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                vi0 vi0Var = this.sheetsStack.get(i);
                if (vi0Var != null && vi0Var.x()) {
                    cn.F2(vi0Var.mo25d());
                    bVar.addView(vi0Var.mo25d());
                }
            }
        }
    }

    public boolean canBeginSlide() {
        return true;
    }

    public void checkSystemBarColors() {
        Activity parentActivity = getParentActivity();
        if (parentActivity instanceof LaunchActivity) {
            ((LaunchActivity) parentActivity).H(true, true, true);
        }
    }

    public void clearSheets() {
        ArrayList<vi0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.sheetsStack.size() - 1;
            while (true) {
                ArrayList<vi0> arrayList2 = this.sheetsStack;
                if (size >= 0) {
                    arrayList2.get(size).a(true);
                    size--;
                } else {
                    arrayList2.clear();
                    return;
                }
            }
        }
    }

    public void clearViews() {
        View view = this.fragmentView;
        if (view != null) {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup != null) {
                try {
                    onRemoveFromParent();
                    viewGroup.removeViewInLayout(this.fragmentView);
                } catch (Exception e) {
                    rk4.g(e, true);
                }
            }
            this.fragmentView = null;
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            ViewGroup viewGroup2 = (ViewGroup) aVar.getParent();
            if (viewGroup2 != null) {
                try {
                    viewGroup2.removeViewInLayout(this.actionBar);
                } catch (Exception e2) {
                    rk4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        v3b v3bVar = this.simpleActionBar;
        if (v3bVar != null) {
            cn.F2(v3bVar);
            this.simpleActionBar = null;
        }
        clearSheets();
        this.parentLayout = null;
    }

    public boolean clipsScrimUnderOccluders() {
        return false;
    }

    public boolean closeLastFragment() {
        return false;
    }

    public boolean closeOpenMenuOverlay(boolean z) {
        e4b e4bVar = this.simpleMenuOverlay;
        if (e4bVar != null && e4bVar.L) {
            if (z) {
                e4bVar.a(true);
            }
            return true;
        }
        return false;
    }

    public boolean closeSheet() {
        ArrayList<vi0> arrayList = this.sheetsStack;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (this.sheetsStack.get(size).s()) {
                    this.sheetsStack.get(size).p();
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public a createActionBar(Context context) {
        dx5 dx5Var;
        a aVar = new a(context, getResourceProvider());
        f8c.h(d7c.m8, this.themedColors, aVar);
        f8c.l(aVar, 3, d7c.n8, this.themedColors);
        f8c.a(aVar, d7c.t8, this.themedColors, true);
        f8c.l(aVar, 1, d7c.p8, this.themedColors);
        f8c.b(aVar, d7c.s8, this.themedColors, true);
        if (!this.inPreviewMode && !this.inBubbleMode && ((dx5Var = this.parentLayout) == null || !((ActionBarLayout) dx5Var).W0)) {
            return aVar;
        }
        aVar.setOccupyStatusBar(false);
        return aVar;
    }

    public o createArticleViewer(boolean z) {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        if (!z) {
            if ((getLastSheet() instanceof sy) && getLastSheet().s()) {
                return ((sy) getLastSheet()).O;
            }
            dx5 dx5Var = this.parentLayout;
            if ((dx5Var instanceof ActionBarLayout) && ((ActionBarLayout) dx5Var).v() != null && (((ActionBarLayout) this.parentLayout).v().getLastSheet() instanceof sy)) {
                sy syVar = (sy) ((ActionBarLayout) this.parentLayout).v().getLastSheet();
                if (syVar.s()) {
                    return syVar.O;
                }
            }
        }
        o oVar = new o(this);
        sy syVar2 = oVar.O;
        addSheet(syVar2);
        n01.a(syVar2);
        return oVar;
    }

    public nvb createOverlayStoryViewer() {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        nvb nvbVar = new nvb(this);
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && ((ActionBarLayout) dx5Var).b) {
            nvbVar.u1 = true;
        }
        this.sheetsStack.add(nvbVar);
        updateSheetsVisibility();
        return nvbVar;
    }

    public v3b createSimpleActionBar(Context context) {
        dx5 dx5Var;
        v3b v3bVar = new v3b(context, getResourceProvider());
        if (!this.inPreviewMode && !this.inBubbleMode && ((dx5Var = this.parentLayout) == null || !((ActionBarLayout) dx5Var).W0)) {
            return v3bVar;
        }
        v3bVar.setOccupyStatusBar(false);
        return v3bVar;
    }

    public View createView(Context context) {
        return null;
    }

    public boolean d0(MotionEvent motionEvent, boolean z) {
        return isSwipeBackEnabled(motionEvent);
    }

    public void detachSheets() {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                vi0 vi0Var = this.sheetsStack.get(i);
                if (vi0Var != null && vi0Var.x()) {
                    cn.F2(vi0Var.mo25d());
                }
            }
        }
    }

    public void dismissCurrentDialog() {
        Dialog dialog = this.visibleDialog;
        if (dialog == null) {
            return;
        }
        try {
            dialog.dismiss();
            this.visibleDialog = null;
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public boolean dismissDialogOnPause(Dialog dialog) {
        return true;
    }

    public boolean drawEdgeNavigationBar() {
        return isSupportEdgeToEdge();
    }

    public void dumpCanvas() {
        Typeface typeface = cn.a;
    }

    public boolean extendActionMode(Menu menu) {
        return false;
    }

    public void finishFragment() {
        xi0 xi0Var;
        Dialog dialog = this.parentDialog;
        if (dialog != null) {
            dialog.dismiss();
        } else if (this.inPreviewMode && (xi0Var = this.previewDelegate) != null) {
            ((wo3) ((zj9) xi0Var).b).a();
        } else {
            finishFragment(true);
        }
    }

    public void finishPreviewFragment() {
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null) {
            ((ActionBarLayout) dx5Var).t();
        }
    }

    public k5 getAccountInstance() {
        return k5.a(this.currentAccount);
    }

    public a getActionBar() {
        return this.actionBar;
    }

    public Bundle getArguments() {
        return this.arguments;
    }

    public o getArticleViewer() {
        if ((getLastSheet() instanceof sy) && getLastSheet().s()) {
            return ((sy) getLastSheet()).O;
        }
        dx5 dx5Var = this.parentLayout;
        if ((dx5Var instanceof ActionBarLayout) && ((ActionBarLayout) dx5Var).v() != null && (((ActionBarLayout) this.parentLayout).v().getLastSheet() instanceof sy)) {
            sy syVar = (sy) ((ActionBarLayout) this.parentLayout).v().getLastSheet();
            if (syVar.s()) {
                return syVar.O;
            }
            return null;
        }
        return null;
    }

    public yw5 getBackButtonState() {
        a aVar = this.actionBar;
        if (aVar != null) {
            return aVar.getBackButtonState();
        }
        return null;
    }

    public zi0 getBaseSimpleGlass() {
        zi0 zi0Var = this.simpleGlass;
        if (zi0Var == null) {
            zi0 zi0Var2 = new zi0(this.glassEngine, new i6(this, (byte) 3));
            this.simpleGlass = zi0Var2;
            return zi0Var2;
        }
        return zi0Var;
    }

    public int getBottomInset() {
        return this.bottomInset;
    }

    public q41 getBulletinDelegate() {
        return this.bulletinDelegate;
    }

    public FrameLayout getBulletinLayoutContainer() {
        return getLayoutContainer();
    }

    public int getClassGuid() {
        return this.classGuid;
    }

    public ConnectionsManager getConnectionsManager() {
        return ConnectionsManager.getInstance(getAccountInstance().a);
    }

    public h03 getContactsController() {
        return h03.r(getAccountInstance().a);
    }

    public Context getContext() {
        return getParentActivity();
    }

    public int getCurrentAccount() {
        return this.currentAccount;
    }

    public Animator getCustomSlideTransition(boolean z, boolean z2, float f) {
        return null;
    }

    public gx3 getDownloadController() {
        return gx3.q(getAccountInstance().a);
    }

    public d04 getEdgeToEdgeSupportMode() {
        if (isSupportEdgeToEdge()) {
            return d04.b;
        }
        return d04.a;
    }

    public mk4 getFileLoader() {
        return mk4.I(getAccountInstance().a);
    }

    public boolean getFragmentBeginToShow() {
        return this.fragmentBeginToShow;
    }

    public e getFragmentForAlert(int i) {
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && dx5Var.getFragmentStack().size() > i + 1) {
            return (e) this.parentLayout.getFragmentStack().get((this.parentLayout.getFragmentStack().size() - 2) - i);
        }
        return this;
    }

    public View getFragmentView() {
        return this.fragmentView;
    }

    public k55 getGiftAuctionsController() {
        return k55.c(getAccountInstance().a);
    }

    public boolean getInPassivePreviewMode() {
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) dx5Var;
            if ((actionBarLayout.h && actionBarLayout.N == null) || actionBarLayout.e0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public zn0 getItemOptionsGlassColors() {
        return null;
    }

    public vi0 getLastSheet() {
        ArrayList<vi0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if (this.sheetsStack.get(size).s()) {
                    return this.sheetsStack.get(size);
                }
            }
            return null;
        }
        return null;
    }

    public nvb getLastStoryViewer() {
        ArrayList<vi0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if ((this.sheetsStack.get(size) instanceof nvb) && this.sheetsStack.get(size).s()) {
                    return (nvb) this.sheetsStack.get(size);
                }
            }
            return null;
        }
        return null;
    }

    public FrameLayout getLayoutContainer() {
        View view = this.fragmentView;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof FrameLayout) {
                return (FrameLayout) parent;
            }
            return null;
        }
        return null;
    }

    public un9 getListViewForSimpleGlass() {
        return null;
    }

    public pq6 getLocationController() {
        return pq6.f(getAccountInstance().a);
    }

    public MediaController getMediaController() {
        return MediaController.x();
    }

    public i57 getMediaDataController() {
        return i57.e0(getAccountInstance().a);
    }

    public cq7 getMessagesController() {
        return cq7.w1(getAccountInstance().a);
    }

    public qs7 getMessagesStorage() {
        return qs7.a0(getAccountInstance().a);
    }

    public int getNavigationBarColor() {
        int u0 = d7c.u0(d7c.U6, getResourceProvider());
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                vi0 vi0Var = this.sheetsStack.get(i);
                if (vi0Var.x()) {
                    u0 = vi0Var.e(u0);
                }
            }
        }
        return u0;
    }

    public v28 getNotificationCenter() {
        return v28.f(getAccountInstance().a);
    }

    public t48 getNotificationsController() {
        return t48.n(getAccountInstance().a);
    }

    public SharedPreferences getNotificationsSettings() {
        return getAccountInstance().d();
    }

    public nvb getOrCreateStoryViewer(int i) {
        nvb nvbVar;
        ArrayList<vi0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        nvb nvbVar2 = null;
        if (!arrayList.isEmpty() && (y50.g(1, this.sheetsStack) instanceof nvb)) {
            nvbVar = (nvb) y50.g(1, this.sheetsStack);
        } else {
            nvbVar = null;
        }
        if (nvbVar != null && nvbVar.h != i) {
            nvbVar.o(true);
            removeSheet(nvbVar);
        } else {
            nvbVar2 = nvbVar;
        }
        if (nvbVar2 == null) {
            nvb nvbVar3 = new nvb(this);
            dx5 dx5Var = this.parentLayout;
            if (dx5Var != null && ((ActionBarLayout) dx5Var).b) {
                nvbVar3.u1 = true;
            }
            this.sheetsStack.add(nvbVar3);
            updateSheetsVisibility();
            return nvbVar3;
        }
        return nvbVar2;
    }

    public Activity getParentActivity() {
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null) {
            return dx5Var.getParentActivity();
        }
        return null;
    }

    public dx5 getParentLayout() {
        return this.parentLayout;
    }

    public int getPreviewHeight() {
        return -1;
    }

    public z6c getResourceProvider() {
        return this.resourceProvider;
    }

    public tfa getScrollViewForSimpleGlass() {
        return null;
    }

    public bfa getSecretChatHelper() {
        return bfa.i(getAccountInstance().a);
    }

    public epa getSendMessagesHelper() {
        return epa.B(getAccountInstance().a);
    }

    public v3b getSimpleActionBar() {
        return this.simpleActionBar;
    }

    public int getSimpleGlassBackgroundColorKey() {
        return d7c.U6;
    }

    public int getSimpleGlassTopInset() {
        v3b v3bVar = this.simpleActionBar;
        if (v3bVar != null && v3bVar.getOccupyStatusBar()) {
            return Math.max(this.mSystemInsets.b, cn.m);
        }
        return this.mSystemInsets.b;
    }

    public e4b getSimpleMenuOverlay() {
        ViewGroup viewGroup;
        e eVar = this.simpleMenuOverlayHost;
        if (eVar != null && eVar.fragmentView != null) {
            return eVar.getSimpleMenuOverlay();
        }
        View view = this.fragmentView;
        if (view instanceof FrameLayout) {
            viewGroup = (ViewGroup) view;
        } else {
            v3b v3bVar = this.simpleActionBar;
            if (v3bVar != null && (v3bVar.getParent() instanceof FrameLayout)) {
                viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            } else {
                return null;
            }
        }
        e4b e4bVar = this.simpleMenuOverlay;
        if (e4bVar == null || e4bVar.getParent() != viewGroup) {
            e4b e4bVar2 = this.simpleMenuOverlay;
            if (e4bVar2 != null) {
                e4bVar2.a(false);
                cn.F2(this.simpleMenuOverlay);
            }
            e4b e4bVar3 = new e4b(viewGroup.getContext());
            this.simpleMenuOverlay = e4bVar3;
            viewGroup.addView(e4bVar3, new FrameLayout.LayoutParams(-1, -1));
        }
        return this.simpleMenuOverlay;
    }

    public ArrayList<h8c> getThemeDescriptions() {
        return new ArrayList<>();
    }

    public int getThemedColor(int i) {
        return d7c.u0(i, getResourceProvider());
    }

    public Drawable getThemedDrawable(String str) {
        return d7c.R0(str);
    }

    public Paint getThemedPaint(String str) {
        Paint paint;
        if (getResourceProvider() != null) {
            paint = getResourceProvider().c(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return d7c.W0(str);
    }

    public yuc getUserConfig() {
        return yuc.h(getAccountInstance().a);
    }

    public Dialog getVisibleDialog() {
        return this.visibleDialog;
    }

    public boolean hasForceLightStatusBar() {
        return false;
    }

    public boolean hasOwnBackground() {
        return this.hasOwnBackground;
    }

    public boolean hasSheet() {
        ArrayList<vi0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            return true;
        }
        return false;
    }

    public boolean hasShownFullyVisibleSheet() {
        if (hasSheet()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if (this.sheetsStack.get(size).s() && this.sheetsStack.get(size).h()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public boolean hasShownSheet() {
        if (hasSheet()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if (this.sheetsStack.get(size).s()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public boolean hasStoryViewer() {
        if (getLastStoryViewer() != null) {
            return true;
        }
        return false;
    }

    public boolean hideKeyboardOnShow() {
        return true;
    }

    public boolean isActionBarCrossfadeEnabled() {
        if (this.actionBar != null) {
            return true;
        }
        return false;
    }

    public boolean isBeginToShow() {
        return this.fragmentBeginToShow;
    }

    public boolean isBotView(View view) {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                this.sheetsStack.get(i);
            }
        }
        return false;
    }

    public boolean isFinishing() {
        return this.finishing;
    }

    public boolean isInBubbleMode() {
        return this.inBubbleMode;
    }

    public boolean isInPreviewMode() {
        return this.inPreviewMode;
    }

    public boolean isLastFragment() {
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && dx5Var.getLastFragment() == this) {
            return true;
        }
        return false;
    }

    public boolean isLightStatusBar() {
        int v0;
        if (getLastStoryViewer() == null || getLastStoryViewer().K0) {
            if (!hasForceLightStatusBar() || d7c.B0().o()) {
                z6c resourceProvider = getResourceProvider();
                int i = d7c.m8;
                a aVar = this.actionBar;
                if (aVar != null && aVar.E()) {
                    i = d7c.q8;
                } else if (this.simpleActionBar != null) {
                    i = d7c.U6;
                }
                if (resourceProvider != null) {
                    v0 = resourceProvider.f(i);
                } else {
                    v0 = d7c.v0(null, i, true);
                }
                if (mr2.h(v0) <= 0.699999988079071d) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    public boolean isPaused() {
        return this.isPaused;
    }

    public boolean isRemovingFromStack() {
        return this.removingFromStack;
    }

    public boolean isStoryViewer(View view) {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                vi0 vi0Var = this.sheetsStack.get(i);
                if ((vi0Var instanceof nvb) && view == ((nvb) vi0Var).s) {
                    return true;
                }
            }
        }
        return false;
    }

    @Deprecated
    public boolean isSupportEdgeToEdge() {
        return false;
    }

    public boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return true;
    }

    public void movePreviewFragment(float r4) {
        throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.ActionBar.e.movePreviewFragment(float):void");
    }

    public boolean needDelayOpenAnimation() {
        return false;
    }

    public boolean onBackPressed(boolean z) {
        if (closeOpenMenuOverlay(z)) {
            return false;
        }
        if (hasShownSheet()) {
            if (z) {
                closeSheet();
            }
            return false;
        }
        return true;
    }

    public void onBecomeFullyHidden() {
        this.isFullyVisible = false;
        updateSheetsVisibility();
    }

    public void onBecomeFullyVisible() {
        String title;
        this.isFullyVisible = true;
        if (((AccessibilityManager) org.telegram.messenger.a.b.getSystemService("accessibility")).isEnabled()) {
            a actionBar = getActionBar();
            if (actionBar == null) {
                v3b v3bVar = this.simpleActionBar;
                if (v3bVar != null) {
                    title = v3bVar.getTitle();
                }
            } else {
                title = actionBar.getTitle();
            }
            if (!TextUtils.isEmpty(title)) {
                setParentActivityTitle(title);
            }
        }
        Runnable runnable = this.fullyVisibleListener;
        if (runnable != null) {
            this.fullyVisibleListener = null;
            runnable.run();
        }
        updateSheetsVisibility();
        checkSystemBarColors();
    }

    public void onBeginSlide() {
        try {
            Dialog dialog = this.visibleDialog;
            if (dialog != null && dialog.isShowing()) {
                this.visibleDialog.dismiss();
                this.visibleDialog = null;
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.H0 = false;
            aVar.X();
            s6 s6Var = aVar.I;
            if (s6Var != null) {
                int childCount = s6Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = s6Var.getChildAt(i);
                    if (childAt instanceof t7) {
                        ((t7) childAt).p();
                    }
                }
            }
        }
    }

    public AnimatorSet onCustomTransitionAnimation(boolean z, Runnable runnable) {
        return null;
    }

    public boolean onFragmentCreate() {
        return true;
    }

    public void onFragmentDestroy() {
        boolean z;
        getConnectionsManager().cancelRequestsForGuid(this.classGuid);
        getMessagesStorage().k(this.classGuid);
        this.isFinished = true;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setEnabled(false);
        }
        v3b v3bVar = this.simpleActionBar;
        if (v3bVar != null) {
            v3bVar.setEnabled(false);
        }
        if (hasForceLightStatusBar() && !cn.S1() && getParentLayout().getLastFragment() == this && getParentActivity() != null && !this.finishing) {
            Activity parentActivity = getParentActivity();
            if (d7c.v0(null, d7c.m8, false) == -1) {
                z = true;
            } else {
                z = false;
            }
            cn.o3(parentActivity, z);
        }
        ArrayList<vi0> arrayList = this.sheetsStack;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                vi0 vi0Var = this.sheetsStack.get(size);
                vi0Var.b(false);
                vi0Var.a(true);
                this.sheetsStack.remove(size);
            }
        }
    }

    public ipd onInsetsInternal(View view, ipd ipdVar) {
        int i = 0;
        x26 J0 = cn.J0(ipdVar, false);
        this.mSystemInsets = J0;
        ViewGroup viewGroup = this.listViewForSimpleGlass;
        if (viewGroup != null) {
            zi0.i(viewGroup, getSimpleGlassTopInset(), this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
        }
        if (this.navigationBarFadeView != null) {
            if (this.mSystemInsets.d < cn.M(40.0f)) {
                i = 8;
            }
            this.navigationBarFadeView.getLayoutParams().height = this.mSystemInsets.d;
            this.navigationBarFadeView.setVisibility(i);
        }
        int i2 = J0.a;
        int i3 = J0.b;
        int i4 = J0.c;
        int i5 = J0.d;
        this.bottomInset = i5;
        onInsets(i2, i3, i4, i5);
        return ipd.b;
    }

    public void onPause() {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.H0 = false;
            aVar.X();
            s6 s6Var = aVar.I;
            if (s6Var != null) {
                int childCount = s6Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = s6Var.getChildAt(i);
                    if (childAt instanceof t7) {
                        ((t7) childAt).p();
                    }
                }
            }
        }
        e4b e4bVar = this.simpleMenuOverlay;
        if (e4bVar != null) {
            e4bVar.a(false);
        }
        this.isPaused = true;
        try {
            Dialog dialog = this.visibleDialog;
            if (dialog != null && dialog.isShowing() && dismissDialogOnPause(this.visibleDialog)) {
                this.visibleDialog.dismiss();
                this.visibleDialog = null;
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        if (getLastStoryViewer() != null) {
            nvb lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.v1 = true;
            mvb mvbVar = lastStoryViewer.D0;
            if (mvbVar != null) {
                mvbVar.release(null);
                lastStoryViewer.D0 = null;
            }
            if (!gn6.b(lastStoryViewer.E0)) {
                dn6 dn6Var = lastStoryViewer.H0;
                if (dn6Var != null) {
                    dn6Var.e(0L, null);
                }
                cn6 cn6Var = lastStoryViewer.E0;
                if (cn6Var != null) {
                    if (cn6Var.n) {
                        cn6Var.d();
                    } else {
                        cn6Var.h();
                    }
                    lastStoryViewer.E0 = null;
                }
            }
            ev9 ev9Var = lastStoryViewer.x1;
            if (ev9Var != null) {
                ev9Var.b();
            }
            getLastStoryViewer().U();
        }
    }

    public void onRemoveFromParent() {
        ArrayList<vi0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            updateSheetsVisibility();
        }
    }

    public void onResume() {
        this.isPaused = false;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.H0 = true;
            aVar.X();
        }
        if (getLastStoryViewer() != null) {
            nvb lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.v1 = false;
            if (!o.u().Z && lastStoryViewer.w() != null) {
                lastStoryViewer.w().W0(false);
            }
            ev9 ev9Var = lastStoryViewer.x1;
            if (ev9Var != null) {
                ev9Var.a(false);
            }
            getLastStoryViewer().U();
        }
    }

    public void onTransitionAnimationEnd(boolean z, boolean z2) {
        this.inTransitionAnimation = false;
    }

    public void onTransitionAnimationStart(boolean z, boolean z2) {
        this.inTransitionAnimation = true;
        if (z) {
            this.fragmentBeginToShow = true;
        }
    }

    public void onViewCreated(View view) {
        this.glassEngine.i(view);
    }

    public View performCreateView(Context context) {
        un9 un9Var;
        View createView = createView(context);
        un9 listViewForSimpleGlass = getListViewForSimpleGlass();
        tfa scrollViewForSimpleGlass = getScrollViewForSimpleGlass();
        if (listViewForSimpleGlass != null) {
            un9Var = listViewForSimpleGlass;
        } else {
            un9Var = scrollViewForSimpleGlass;
        }
        this.listViewForSimpleGlass = un9Var;
        if (un9Var != null && (createView instanceof FrameLayout)) {
            zi0 baseSimpleGlass = getBaseSimpleGlass();
            View view = this.simpleActionBar;
            if (view == null) {
                view = this.actionBar;
            }
            if (listViewForSimpleGlass != null) {
                baseSimpleGlass.j((FrameLayout) createView, listViewForSimpleGlass, view, this.resourceProvider);
            } else if (scrollViewForSimpleGlass != null) {
                FrameLayout frameLayout = (FrameLayout) createView;
                z6c z6cVar = this.resourceProvider;
                baseSimpleGlass.n = frameLayout;
                baseSimpleGlass.o = scrollViewForSimpleGlass;
                baseSimpleGlass.p = new yi0(scrollViewForSimpleGlass, frameLayout, (byte) 0);
                ia5 ia5Var = baseSimpleGlass.a;
                ia5Var.getClass();
                scrollViewForSimpleGlass.P.add(new ca5(ia5Var, scrollViewForSimpleGlass));
                da5 da5Var = new da5(ia5Var);
                ArrayList arrayList = scrollViewForSimpleGlass.N;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    scrollViewForSimpleGlass.N = arrayList;
                }
                if (!arrayList.contains(da5Var)) {
                    scrollViewForSimpleGlass.N.add(da5Var);
                }
                scrollViewForSimpleGlass.setClipToPadding(false);
                baseSimpleGlass.l(frameLayout, view, z6cVar);
            }
            if (useFadeDrawableForActionBar() && view != null) {
                view.setBackground(baseSimpleGlass.b(view));
            }
            zi0.i(this.listViewForSimpleGlass, getSimpleGlassTopInset(), this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
            if (drawEdgeNavigationBar()) {
                View view2 = new View(context);
                this.navigationBarFadeView = view2;
                view2.setBackground(baseSimpleGlass.d(view2));
                FrameLayout.LayoutParams e = eff.e(-1, 0, 80);
                e.height = this.mSystemInsets.d;
                ((FrameLayout) createView).addView(this.navigationBarFadeView, e);
            }
        }
        onViewCreated(createView);
        return createView;
    }

    public boolean presentFragment(e eVar, boolean z, boolean z2) {
        dx5 dx5Var;
        if (allowPresentFragment() && (dx5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) dx5Var;
            actionBarLayout.getClass();
            ax5 ax5Var = new ax5(eVar);
            ax5Var.b = z;
            ax5Var.c = z2;
            ax5Var.d = true;
            ax5Var.e = false;
            ax5Var.f = null;
            if (actionBarLayout.R(ax5Var)) {
                return true;
            }
        }
        return false;
    }

    public boolean presentFragmentAsPreview(e eVar) {
        dx5 dx5Var;
        if (allowPresentFragment() && (dx5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) dx5Var;
            actionBarLayout.getClass();
            ax5 ax5Var = new ax5(eVar);
            ax5Var.e = true;
            if (actionBarLayout.R(ax5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean presentFragmentAsPreviewWithMenu(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        dx5 dx5Var;
        if (allowPresentFragment() && (dx5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) dx5Var;
            actionBarLayout.getClass();
            ax5 ax5Var = new ax5(eVar);
            ax5Var.e = true;
            ax5Var.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
            if (actionBarLayout.R(ax5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void removeSelfFromStack(boolean z) {
        dx5 dx5Var;
        if (!this.isFinished && (dx5Var = this.parentLayout) != null) {
            Dialog dialog = this.parentDialog;
            if (dialog != null) {
                dialog.dismiss();
            } else {
                ((ActionBarLayout) dx5Var).c0(this, z);
            }
        }
    }

    public void removeSheet(vi0 vi0Var) {
        ArrayList<vi0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(vi0Var);
        updateSheetsVisibility();
    }

    public void resetFragment() {
        if (this.isFinished) {
            clearViews();
            this.isFinished = false;
            this.finishing = false;
        }
    }

    public void resumeDelayedFragmentAnimation() {
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) dx5Var;
            actionBarLayout.b1 = true;
            Runnable runnable = actionBarLayout.e;
            if (runnable != null && actionBarLayout.d == null) {
                cn.r(runnable);
                actionBarLayout.e.run();
                actionBarLayout.e = null;
            }
        }
    }

    public void setBulletinDelegate(q41 q41Var) {
        this.bulletinDelegate = q41Var;
    }

    public void setCurrentAccount(int i) {
        if (this.fragmentView == null) {
            this.currentAccount = i;
        } else {
            qac.g("trying to set current account when fragment UI already created");
        }
    }

    public void setFinishing(boolean z) {
        this.finishing = z;
    }

    public void setFragmentPanTranslationOffset(int i) {
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null) {
            dx5Var.setFragmentPanTranslationOffset(i);
        }
    }

    public void setFragmentView(View view) {
        this.fragmentView = view;
    }

    public void setHasOwnBackground(boolean z) {
        this.hasOwnBackground = z;
    }

    public void setInBubbleMode(boolean z) {
        this.inBubbleMode = z;
    }

    public void setInMenuMode(boolean z) {
        this.inMenuMode = z;
    }

    public void setInPreviewMode(boolean z) {
        this.inPreviewMode = z;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.setOccupyStatusBar(!z);
        }
        v3b v3bVar = this.simpleActionBar;
        if (v3bVar != null) {
            v3bVar.setOccupyStatusBar(!this.inPreviewMode);
        }
    }

    public void setKeyboardHeightFromParent(int i) {
        if (this.sheetsStack != null) {
            for (int i2 = 0; i2 < this.sheetsStack.size(); i2++) {
                vi0 vi0Var = this.sheetsStack.get(i2);
                if (vi0Var != null) {
                    vi0Var.g(i);
                }
            }
        }
    }

    public void setNavigationBarColor(int i) {
        boolean z;
        if (!isSupportEdgeToEdge()) {
            Activity parentActivity = getParentActivity();
            if (parentActivity instanceof LaunchActivity) {
                ((LaunchActivity) parentActivity).E0(i);
            } else if (parentActivity != null) {
                Window window = parentActivity.getWindow();
                if (Build.VERSION.SDK_INT >= 26 && window != null) {
                    window.getNavigationBarColor();
                }
            }
            if (cn.B(i) >= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            cn.l3(parentActivity, z);
            dx5 dx5Var = this.parentLayout;
            if (dx5Var != null) {
                dx5Var.setNavigationBarColor(i);
            }
        }
    }

    public void setParentActivityTitle(CharSequence charSequence) {
        Activity parentActivity = getParentActivity();
        if (parentActivity != null) {
            parentActivity.setTitle(charSequence);
        }
    }

    public void setParentFragment(e eVar) {
        setParentLayout(eVar.parentLayout);
        this.fragmentView = createView(this.parentLayout.getView().getContext());
    }

    public void setParentGlass(RectF rectF, Runnable runnable) {
        if (this.simpleGlass != null) {
            ia5 ia5Var = this.glassEngine;
            RectF rectF2 = ia5Var.e;
            if (rectF == null) {
                if (!rectF2.isEmpty()) {
                    rectF2.setEmpty();
                    ia5Var.f = true;
                }
            } else if (!rectF2.equals(rectF)) {
                rectF2.set(rectF);
                ia5Var.f = true;
            }
            this.simpleGlass.k = runnable;
        }
    }

    public void setParentLayout(dx5 dx5Var) {
        boolean z;
        dx5 dx5Var2;
        boolean z2;
        ViewGroup viewGroup;
        if (this.parentLayout != dx5Var) {
            this.parentLayout = dx5Var;
            if (dx5Var != null && ((ActionBarLayout) dx5Var).f) {
                z = true;
            } else {
                z = false;
            }
            this.inBubbleMode = z;
            View view = this.fragmentView;
            if (view != null) {
                ViewGroup viewGroup2 = (ViewGroup) view.getParent();
                if (viewGroup2 != null) {
                    try {
                        onRemoveFromParent();
                        viewGroup2.removeViewInLayout(this.fragmentView);
                    } catch (Exception e) {
                        rk4.g(e, true);
                    }
                }
                dx5 dx5Var3 = this.parentLayout;
                if (dx5Var3 != null && dx5Var3.getView().getContext() != this.fragmentView.getContext()) {
                    this.fragmentView = null;
                    clearSheets();
                }
            }
            if (this.actionBar != null) {
                dx5 dx5Var4 = this.parentLayout;
                if (dx5Var4 != null && dx5Var4.getView().getContext() != this.actionBar.getContext()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                a aVar = this.actionBar;
                if ((aVar.O || z2) && (viewGroup = (ViewGroup) aVar.getParent()) != null) {
                    try {
                        viewGroup.removeViewInLayout(this.actionBar);
                    } catch (Exception e2) {
                        rk4.g(e2, true);
                    }
                }
                if (z2) {
                    this.actionBar = null;
                }
            }
            if (this.simpleActionBar != null && (dx5Var2 = this.parentLayout) != null && dx5Var2.getView().getContext() != this.simpleActionBar.getContext()) {
                cn.F2(this.simpleActionBar);
                this.simpleActionBar = null;
            }
            if (this.parentLayout != null && useSimpleActionBar()) {
                if (this.simpleActionBar == null) {
                    v3b createSimpleActionBar = createSimpleActionBar(this.parentLayout.getView().getContext());
                    this.simpleActionBar = createSimpleActionBar;
                    createSimpleActionBar.setMenuOverlayProvider(new si0(this, (byte) 0));
                    return;
                }
                return;
            }
            dx5 dx5Var5 = this.parentLayout;
            if (dx5Var5 != null && this.actionBar == null) {
                a createActionBar = createActionBar(dx5Var5.getView().getContext());
                this.actionBar = createActionBar;
                if (createActionBar != null) {
                    createActionBar.x0 = this;
                }
            }
        }
    }

    public void setPaused(boolean z) {
        if (this.isPaused == z) {
            return;
        }
        if (z) {
            onPause();
        } else {
            onResume();
        }
    }

    public void setPreviewDelegate(xi0 xi0Var) {
        this.previewDelegate = xi0Var;
    }

    public void setRemovingFromStack(boolean z) {
        this.removingFromStack = z;
    }

    public void setResourceProvider(z6c z6cVar) {
        this.resourceProvider = z6cVar;
    }

    public void setSimpleMenuOverlayHost(e eVar) {
        this.simpleMenuOverlayHost = eVar;
    }

    public void setTitleOverlayText(String str, int i, Runnable runnable) {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.T(str, i, runnable);
        }
    }

    public void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        a aVar = this.actionBar;
        if (aVar != null && aVar.O) {
            setTitleOverlayText(str, i, runnable);
        }
    }

    public void setVisibleDialog(Dialog dialog) {
        this.visibleDialog = dialog;
    }

    public void setupBulletinGlass(u51 u51Var) {
        float f;
        y41 y41Var = u51Var.e;
        if (this.simpleGlass != null && this.fragmentView != null && y41Var != null && y41Var.canHaveGlassBackground()) {
            final ho0 c = this.simpleGlass.c.c(y41Var, null, false);
            c.q(che.c(getResourceProvider()));
            if (u51Var.l) {
                f = 24.0f;
            } else {
                f = 16.0f;
            }
            c.s(cn.M(f));
            y41Var.setGlassBackground(c, new Runnable() {
                @Override
                public final void run() {
                    ia5 ia5Var = e.this.glassEngine;
                    ArrayList arrayList = ia5Var.c;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (((ha5) arrayList.get(size)).b == c && ((ha5) arrayList.remove(size)).i) {
                            ia5Var.f = true;
                        }
                    }
                }
            });
        }
    }

    public boolean shouldOverrideSlideTransition(boolean z, boolean z2) {
        return false;
    }

    public dx5[] showAsSheet(e eVar, wi0 wi0Var) {
        if (getParentActivity() == null) {
            return null;
        }
        dx5[] dx5VarArr = {new xw5(getParentActivity(), new wg0(r8, (byte) 1))};
        dx5VarArr[0].setIsSheet(true);
        LaunchActivity.N1.T.add(dx5VarArr[0]);
        eVar.onTransitionAnimationStart(true, false);
        d dVar = new d(getParentActivity(), eVar.getResourceProvider(), wi0Var, eVar.isSupportEdgeToEdge(), eVar, dx5VarArr, r8);
        h01[] h01VarArr = {dVar};
        if (wi0Var != null) {
            dVar.n0(false);
            h01VarArr[0].W0 = wi0Var.a;
        }
        h01 h01Var = h01VarArr[0];
        eVar.parentDialog = h01Var;
        h01Var.T0 = true;
        h01Var.show();
        return dx5VarArr;
    }

    public Dialog showDialog(Dialog dialog, boolean z, DialogInterface.OnDismissListener onDismissListener) {
        dx5 dx5Var;
        if (dialog != null && (dx5Var = this.parentLayout) != null && !((ActionBarLayout) dx5Var).z()) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) this.parentLayout;
            if (!actionBarLayout.U && (z || !actionBarLayout.i())) {
                ArrayList<vi0> arrayList = this.sheetsStack;
                if (arrayList != null) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (this.sheetsStack.get(size).s() && this.sheetsStack.get(size).t(dialog)) {
                            return dialog;
                        }
                    }
                }
                try {
                    Dialog dialog2 = this.visibleDialog;
                    if (dialog2 != null) {
                        dialog2.dismiss();
                        this.visibleDialog = null;
                    }
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                try {
                    this.visibleDialog = dialog;
                    dialog.setCanceledOnTouchOutside(true);
                    this.visibleDialog.setOnDismissListener(new ch(this, onDismissListener, (byte) 2));
                    this.visibleDialog.show();
                    return this.visibleDialog;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                }
            }
        }
        return null;
    }

    public boolean showSimpleMenu(View view, RectF rectF, int i, int i2, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, Runnable runnable) {
        e4b simpleMenuOverlay;
        if (this.simpleGlass != null && this.simpleActionBar != null && view.isAttachedToWindow() && view.getWidth() > 0 && (simpleMenuOverlay = getSimpleMenuOverlay()) != null) {
            if (simpleMenuOverlay.L) {
                return true;
            }
            h4b h4bVar = this.simpleButtonMenuHost;
            if (h4bVar == null) {
                h4bVar = new h4b(simpleMenuOverlay, this.simpleGlass, getResourceProvider());
                this.simpleButtonMenuHost = h4bVar;
            }
            h4b h4bVar2 = h4bVar;
            if (!h4bVar.f) {
                h4bVar.e = view;
            }
            boolean z2 = h4bVar2.f;
            if (!z2) {
                h4bVar2.n = z;
            }
            if (!z2) {
                h4bVar2.r = rectF;
                h4bVar2.s = i;
                h4bVar2.w = i2;
            }
            simpleMenuOverlay.setOnClosed(runnable);
            simpleMenuOverlay.h(this.simpleButtonMenuHost, null, actionBarPopupWindow$ActionBarPopupWindowLayout);
            return true;
        }
        return false;
    }

    public void startActivityForResult(Intent intent, int i) {
        ActionBarLayout actionBarLayout;
        Activity activity;
        dx5 dx5Var = this.parentLayout;
        if (dx5Var != null && (activity = (actionBarLayout = (ActionBarLayout) dx5Var).U0) != null) {
            if (actionBarLayout.d0) {
                AnimatorSet animatorSet = actionBarLayout.O;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    actionBarLayout.O = null;
                }
                if (actionBarLayout.I0 != null) {
                    actionBarLayout.H();
                } else if (actionBarLayout.J0 != null) {
                    actionBarLayout.L();
                }
                actionBarLayout.s.invalidate();
            }
            if (intent != null) {
                activity.startActivityForResult(intent, i);
            }
        }
    }

    public void updateSheetsVisibility() {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                vi0 vi0Var = this.sheetsStack.get(i);
                boolean z = true;
                if (i != this.sheetsStack.size() - 1 || !this.isFullyVisible) {
                    z = false;
                }
                vi0Var.b(z);
            }
        }
    }

    public boolean useFadeDrawableForActionBar() {
        return true;
    }

    public boolean useSimpleActionBar() {
        return false;
    }

    public void whenFullyVisible(Runnable runnable) {
        this.fullyVisibleListener = runnable;
    }

    public void removeSelfFromStack() {
        removeSelfFromStack(false);
    }

    public void onBottomSheetCreated() {
    }

    public void onFragmentClosed() {
    }

    public void onLowMemory() {
    }

    public void onPanTransitionEnd() {
    }

    public void onPanTransitionStart() {
    }

    public void onPreviewOpenAnimationEnd() {
    }

    public void onThemeColorsChanged() {
    }

    public void onUserLeaveHint() {
    }

    public void saveKeyboardPositionBeforeTransition() {
    }

    public void addThemeColorKeys(HashSet<Integer> hashSet) {
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public void onDialogDismiss(Dialog dialog) {
    }

    public void onPanTranslationUpdate(float f) {
    }

    public void restoreSelfArgs(Bundle bundle) {
    }

    public void saveSelfArgs(Bundle bundle) {
    }

    public void setPreviewOpenedProgress(float f) {
    }

    public void setPreviewReplaceProgress(float f) {
    }

    public boolean finishFragment(boolean z) {
        dx5 dx5Var;
        if (this.isFinished || (dx5Var = this.parentLayout) == null) {
            return false;
        }
        this.finishing = true;
        ((ActionBarLayout) dx5Var).k(z, false);
        return true;
    }

    public boolean presentFragment(e eVar, boolean z) {
        dx5 dx5Var;
        return allowPresentFragment() && (dx5Var = this.parentLayout) != null && ((ActionBarLayout) dx5Var).T(eVar, z);
    }

    public boolean presentFragment(e eVar) {
        dx5 dx5Var;
        return allowPresentFragment() && (dx5Var = this.parentLayout) != null && ((ActionBarLayout) dx5Var).S(eVar);
    }

    public boolean presentFragment(ax5 ax5Var) {
        dx5 dx5Var;
        return allowPresentFragment() && (dx5Var = this.parentLayout) != null && ((ActionBarLayout) dx5Var).R(ax5Var);
    }

    public void onSlideProgress(boolean z, float f) {
    }

    public void onTransitionAnimationProgress(boolean z, float f) {
    }

    public void prepareFragmentToSlide(boolean z, boolean z2) {
    }

    public void onActivityResultFragment(int i, int i2, Intent intent) {
    }

    public void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
    }

    public nvb getOrCreateStoryViewer() {
        ArrayList<vi0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        nvb nvbVar = (arrayList.isEmpty() || !(y50.g(1, this.sheetsStack) instanceof nvb)) ? null : (nvb) y50.g(1, this.sheetsStack);
        if (nvbVar == null) {
            nvbVar = new nvb(this);
            dx5 dx5Var = this.parentLayout;
            if (dx5Var != null && ((ActionBarLayout) dx5Var).b) {
                nvbVar.u1 = true;
            }
            this.sheetsStack.add(nvbVar);
            updateSheetsVisibility();
        }
        return nvbVar;
    }

    public boolean showSimpleMenu(View view, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout, boolean z, Runnable runnable) {
        return showSimpleMenu(view, null, 0, 0, actionBarPopupWindow$ActionBarPopupWindowLayout, z, runnable);
    }

    public void showSimpleMenu(View view, d76 d76Var, boolean z) {
        showSimpleMenu(view, d76Var, z, 0, 0);
    }

    public void showSimpleMenu(View view, d76 d76Var, boolean z, int i, int i2) {
        ViewGroup viewGroup = d76Var.H;
        if ((viewGroup instanceof ActionBarPopupWindow$ActionBarPopupWindowLayout) && showSimpleMenu(view, null, i, i2, (ActionBarPopupWindow$ActionBarPopupWindowLayout) viewGroup, z, null)) {
            d76Var.p = new ti0(this, (byte) 0);
        } else {
            d76Var.c0();
        }
    }

    public dx5[] showAsSheet(e eVar) {
        return showAsSheet(eVar, null);
    }

    public Dialog showDialog(Dialog dialog, DialogInterface.OnDismissListener onDismissListener) {
        return showDialog(dialog, false, onDismissListener);
    }

    public Dialog showDialog(Dialog dialog) {
        return showDialog(dialog, false, null);
    }

    public void onInsets(int i, int i2, int i3, int i4) {
    }
}
