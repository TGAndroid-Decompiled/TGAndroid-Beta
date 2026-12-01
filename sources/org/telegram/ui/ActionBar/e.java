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
    private d21 bulletinDelegate;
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
    protected xn5 parentLayout;
    private mg0 previewDelegate;
    private boolean removingFromStack;
    protected ysb resourceProvider;
    public ArrayList<kg0> sheetsStack;
    protected kqa simpleActionBar;
    private pg0 simpleGlass;
    private tqa simpleMenuOverlay;
    private e simpleMenuOverlayHost;
    public Dialog visibleDialog;
    protected int currentAccount = bgc.t0;
    protected boolean hasOwnBackground = false;
    protected boolean isPaused = true;
    protected boolean inTransitionAnimation = false;
    protected final k15 glassEngine = new k15();
    private final ysb themedColors = new fd(this, (byte) 1);
    protected lt5 mSystemInsets = lt5.e;
    protected int classGuid = ConnectionsManager.generateClassGuid();

    public e(Bundle bundle) {
        this.arguments = bundle;
        setBulletinDelegate(new jg0(this, (byte) 0));
    }

    public static boolean hasFullyVisibleSheets(e eVar) {
        b44 v;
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
        b44 v;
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

    public boolean W(MotionEvent motionEvent, boolean z) {
        return isSwipeBackEnabled(motionEvent);
    }

    public void addSheet(kg0 kg0Var) {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        nhb lastStoryViewer = getLastStoryViewer();
        if (lastStoryViewer != null) {
            lastStoryViewer.w0 = kg0Var;
            kg0Var.n(new fa8(lastStoryViewer, (byte) 3));
        }
        this.sheetsStack.add(kg0Var);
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
                kg0 kg0Var = this.sheetsStack.get(i);
                if (kg0Var != null && kg0Var.x()) {
                    gl.C2(kg0Var.d());
                    bVar.addView(kg0Var.d());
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
        ArrayList<kg0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            int size = this.sheetsStack.size() - 1;
            while (true) {
                ArrayList<kg0> arrayList2 = this.sheetsStack;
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
                    ae4.g(e, true);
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
                    ae4.g(e2, true);
                }
            }
            this.actionBar = null;
        }
        kqa kqaVar = this.simpleActionBar;
        if (kqaVar != null) {
            gl.C2(kqaVar);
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
        tqa tqaVar = this.simpleMenuOverlay;
        if (tqaVar != null && tqaVar.I) {
            if (z) {
                tqaVar.a(true);
            }
            return true;
        }
        return false;
    }

    public boolean closeSheet() {
        ArrayList<kg0> arrayList = this.sheetsStack;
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
        xn5 xn5Var;
        a aVar = new a(context, getResourceProvider());
        aub.h(ctb.s8, this.themedColors, aVar);
        aub.l(aVar, 3, ctb.t8, this.themedColors);
        aub.a(aVar, ctb.z8, this.themedColors, true);
        aub.l(aVar, 1, ctb.v8, this.themedColors);
        aub.b(aVar, ctb.y8, this.themedColors, true);
        if (!this.inPreviewMode && !this.inBubbleMode && ((xn5Var = this.parentLayout) == null || !((ActionBarLayout) xn5Var).T0)) {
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
            if ((getLastSheet() instanceof rw) && getLastSheet().s()) {
                return ((rw) getLastSheet()).L;
            }
            xn5 xn5Var = this.parentLayout;
            if ((xn5Var instanceof ActionBarLayout) && ((ActionBarLayout) xn5Var).v() != null && (((ActionBarLayout) this.parentLayout).v().getLastSheet() instanceof rw)) {
                rw rwVar = (rw) ((ActionBarLayout) this.parentLayout).v().getLastSheet();
                if (rwVar.s()) {
                    return rwVar.L;
                }
            }
        }
        o oVar = new o(this);
        rw rwVar2 = oVar.L;
        addSheet(rwVar2);
        ey0.a(rwVar2);
        return oVar;
    }

    public nhb createOverlayStoryViewer() {
        if (this.sheetsStack == null) {
            this.sheetsStack = new ArrayList<>();
        }
        nhb nhbVar = new nhb(this);
        xn5 xn5Var = this.parentLayout;
        if (xn5Var != null && ((ActionBarLayout) xn5Var).b) {
            nhbVar.r1 = true;
        }
        this.sheetsStack.add(nhbVar);
        updateSheetsVisibility();
        return nhbVar;
    }

    public kqa createSimpleActionBar(Context context) {
        xn5 xn5Var;
        kqa kqaVar = new kqa(context, getResourceProvider());
        if (!this.inPreviewMode && !this.inBubbleMode && ((xn5Var = this.parentLayout) == null || !((ActionBarLayout) xn5Var).T0)) {
            return kqaVar;
        }
        kqaVar.setOccupyStatusBar(false);
        return kqaVar;
    }

    public View createView(Context context) {
        return null;
    }

    public void detachSheets() {
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                kg0 kg0Var = this.sheetsStack.get(i);
                if (kg0Var != null && kg0Var.x()) {
                    gl.C2(kg0Var.d());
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
            ae4.g(e, true);
        }
    }

    public boolean dismissDialogOnPause(Dialog dialog) {
        return true;
    }

    public boolean drawEdgeNavigationBar() {
        return isSupportEdgeToEdge();
    }

    public void dumpCanvas() {
        Typeface typeface = gl.a;
    }

    public boolean extendActionMode(Menu menu) {
        return false;
    }

    public void finishFragment() {
        mg0 mg0Var;
        Dialog dialog = this.parentDialog;
        if (dialog != null) {
            dialog.dismiss();
        } else if (this.inPreviewMode && (mg0Var = this.previewDelegate) != null) {
            ((qj3) ((fg9) mg0Var).b).a();
        } else {
            finishFragment(true);
        }
    }

    public void finishPreviewFragment() {
        xn5 xn5Var = this.parentLayout;
        if (xn5Var != null) {
            ((ActionBarLayout) xn5Var).t();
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
        if ((getLastSheet() instanceof rw) && getLastSheet().s()) {
            return ((rw) getLastSheet()).L;
        }
        xn5 xn5Var = this.parentLayout;
        if ((xn5Var instanceof ActionBarLayout) && ((ActionBarLayout) xn5Var).v() != null && (((ActionBarLayout) this.parentLayout).v().getLastSheet() instanceof rw)) {
            rw rwVar = (rw) ((ActionBarLayout) this.parentLayout).v().getLastSheet();
            if (rwVar.s()) {
                return rwVar.L;
            }
            return null;
        }
        return null;
    }

    public sn5 getBackButtonState() {
        a aVar = this.actionBar;
        if (aVar != null) {
            return aVar.getBackButtonState();
        }
        return null;
    }

    public pg0 getBaseSimpleGlass() {
        pg0 pg0Var = this.simpleGlass;
        if (pg0Var == null) {
            pg0 pg0Var2 = new pg0(this.glassEngine, new h6(this, (byte) 4));
            this.simpleGlass = pg0Var2;
            return pg0Var2;
        }
        return pg0Var;
    }

    public int getBottomInset() {
        return this.bottomInset;
    }

    public d21 getBulletinDelegate() {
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

    public pw2 getContactsController() {
        return pw2.r(getAccountInstance().a);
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

    public tr3 getDownloadController() {
        return tr3.q(getAccountInstance().a);
    }

    public su3 getEdgeToEdgeSupportMode() {
        if (isSupportEdgeToEdge()) {
            return su3.b;
        }
        return su3.a;
    }

    public vd4 getFileLoader() {
        return vd4.H(getAccountInstance().a);
    }

    public boolean getFragmentBeginToShow() {
        return this.fragmentBeginToShow;
    }

    public e getFragmentForAlert(int i) {
        xn5 xn5Var = this.parentLayout;
        if (xn5Var != null && xn5Var.getFragmentStack().size() > i + 1) {
            return (e) this.parentLayout.getFragmentStack().get((this.parentLayout.getFragmentStack().size() - 2) - i);
        }
        return this;
    }

    public View getFragmentView() {
        return this.fragmentView;
    }

    public dy4 getGiftAuctionsController() {
        return dy4.c(getAccountInstance().a);
    }

    public boolean getInPassivePreviewMode() {
        xn5 xn5Var = this.parentLayout;
        if (xn5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) xn5Var;
            if ((actionBarLayout.h && actionBarLayout.K == null) || actionBarLayout.b0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public kg0 getLastSheet() {
        ArrayList<kg0> arrayList = this.sheetsStack;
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

    public nhb getLastStoryViewer() {
        ArrayList<kg0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if ((this.sheetsStack.get(size) instanceof nhb) && this.sheetsStack.get(size).s()) {
                    return (nhb) this.sheetsStack.get(size);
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

    public tb9 getListViewForSimpleGlass() {
        return null;
    }

    public pg6 getLocationController() {
        return pg6.f(getAccountInstance().a);
    }

    public MediaController getMediaController() {
        return MediaController.z();
    }

    public ov6 getMediaDataController() {
        return ov6.d0(getAccountInstance().a);
    }

    public fg7 getMessagesController() {
        return fg7.s1(getAccountInstance().a);
    }

    public vi7 getMessagesStorage() {
        return vi7.a0(getAccountInstance().a);
    }

    public int getNavigationBarColor() {
        int v0 = ctb.v0(ctb.a7, getResourceProvider());
        if (this.sheetsStack != null) {
            for (int i = 0; i < this.sheetsStack.size(); i++) {
                kg0 kg0Var = this.sheetsStack.get(i);
                if (kg0Var.x()) {
                    v0 = kg0Var.e(v0);
                }
            }
        }
        return v0;
    }

    public nr7 getNotificationCenter() {
        return nr7.f(getAccountInstance().a);
    }

    public ot7 getNotificationsController() {
        return ot7.n(getAccountInstance().a);
    }

    public SharedPreferences getNotificationsSettings() {
        return getAccountInstance().d();
    }

    public nhb getOrCreateStoryViewer(int i) {
        nhb nhbVar;
        ArrayList<kg0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        nhb nhbVar2 = null;
        if (!arrayList.isEmpty() && (m00.g(1, this.sheetsStack) instanceof nhb)) {
            nhbVar = (nhb) m00.g(1, this.sheetsStack);
        } else {
            nhbVar = null;
        }
        if (nhbVar != null && nhbVar.h != i) {
            nhbVar.o(true);
            removeSheet(nhbVar);
        } else {
            nhbVar2 = nhbVar;
        }
        if (nhbVar2 == null) {
            nhb nhbVar3 = new nhb(this);
            xn5 xn5Var = this.parentLayout;
            if (xn5Var != null && ((ActionBarLayout) xn5Var).b) {
                nhbVar3.r1 = true;
            }
            this.sheetsStack.add(nhbVar3);
            updateSheetsVisibility();
            return nhbVar3;
        }
        return nhbVar2;
    }

    public Activity getParentActivity() {
        xn5 xn5Var = this.parentLayout;
        if (xn5Var != null) {
            return xn5Var.getParentActivity();
        }
        return null;
    }

    public xn5 getParentLayout() {
        return this.parentLayout;
    }

    public int getPreviewHeight() {
        return -1;
    }

    public ysb getResourceProvider() {
        return this.resourceProvider;
    }

    public h3a getScrollViewForSimpleGlass() {
        return null;
    }

    public q2a getSecretChatHelper() {
        return q2a.i(getAccountInstance().a);
    }

    public nca getSendMessagesHelper() {
        return nca.B(getAccountInstance().a);
    }

    public kqa getSimpleActionBar() {
        return this.simpleActionBar;
    }

    public tqa getSimpleMenuOverlay() {
        ViewGroup viewGroup;
        e eVar = this.simpleMenuOverlayHost;
        if (eVar != null && eVar.fragmentView != null) {
            return eVar.getSimpleMenuOverlay();
        }
        View view = this.fragmentView;
        if (view instanceof FrameLayout) {
            viewGroup = (ViewGroup) view;
        } else {
            kqa kqaVar = this.simpleActionBar;
            if (kqaVar != null && (kqaVar.getParent() instanceof FrameLayout)) {
                viewGroup = (ViewGroup) this.simpleActionBar.getParent();
            } else {
                return null;
            }
        }
        tqa tqaVar = this.simpleMenuOverlay;
        if (tqaVar == null || tqaVar.getParent() != viewGroup) {
            tqa tqaVar2 = this.simpleMenuOverlay;
            if (tqaVar2 != null) {
                tqaVar2.a(false);
                gl.C2(this.simpleMenuOverlay);
            }
            tqa tqaVar3 = new tqa(viewGroup.getContext());
            this.simpleMenuOverlay = tqaVar3;
            viewGroup.addView(tqaVar3, new FrameLayout.LayoutParams(-1, -1));
        }
        return this.simpleMenuOverlay;
    }

    public ArrayList<cub> getThemeDescriptions() {
        return new ArrayList<>();
    }

    public int getThemedColor(int i) {
        return ctb.v0(i, getResourceProvider());
    }

    public Drawable getThemedDrawable(String str) {
        return ctb.P0(str);
    }

    public Paint getThemedPaint(String str) {
        Paint paint;
        if (getResourceProvider() != null) {
            paint = getResourceProvider().e(str);
        } else {
            paint = null;
        }
        if (paint != null) {
            return paint;
        }
        return ctb.T0(str);
    }

    public bgc getUserConfig() {
        return bgc.h(getAccountInstance().a);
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
        ArrayList<kg0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            return true;
        }
        return false;
    }

    public boolean hasShownFullyVisibleSheet() {
        if (hasSheet()) {
            for (int size = this.sheetsStack.size() - 1; size >= 0; size--) {
                if (this.sheetsStack.get(size).s() && this.sheetsStack.get(size).i()) {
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
        xn5 xn5Var = this.parentLayout;
        if (xn5Var != null && xn5Var.getLastFragment() == this) {
            return true;
        }
        return false;
    }

    public boolean isLightStatusBar() {
        int w0;
        if (getLastStoryViewer() == null || getLastStoryViewer().H0) {
            if (!hasForceLightStatusBar() || ctb.B0().o()) {
                ysb resourceProvider = getResourceProvider();
                int i = ctb.s8;
                a aVar = this.actionBar;
                if (aVar != null && aVar.C()) {
                    i = ctb.w8;
                } else if (this.simpleActionBar != null) {
                    i = ctb.a7;
                }
                if (resourceProvider != null) {
                    w0 = resourceProvider.g(i);
                } else {
                    w0 = ctb.w0(null, i, true);
                }
                if (yn2.h(w0) <= 0.699999988079071d) {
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
                kg0 kg0Var = this.sheetsStack.get(i);
                if ((kg0Var instanceof nhb) && view == ((nhb) kg0Var).s) {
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
                kqa kqaVar = this.simpleActionBar;
                if (kqaVar != null) {
                    title = kqaVar.getTitle();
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
            ae4.g(e, true);
        }
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.E0 = false;
            aVar.W();
            r6 r6Var = aVar.F;
            if (r6Var != null) {
                int childCount = r6Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = r6Var.getChildAt(i);
                    if (childAt instanceof r7) {
                        ((r7) childAt).p();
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
        kqa kqaVar = this.simpleActionBar;
        if (kqaVar != null) {
            kqaVar.setEnabled(false);
        }
        if (hasForceLightStatusBar() && !gl.P1() && getParentLayout().getLastFragment() == this && getParentActivity() != null && !this.finishing) {
            Activity parentActivity = getParentActivity();
            if (ctb.w0(null, ctb.s8, false) == -1) {
                z = true;
            } else {
                z = false;
            }
            gl.l3(parentActivity, z);
        }
        ArrayList<kg0> arrayList = this.sheetsStack;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                kg0 kg0Var = this.sheetsStack.get(size);
                kg0Var.b(false);
                kg0Var.a(true);
                this.sheetsStack.remove(size);
            }
        }
    }

    public e8d onInsetsInternal(View view, e8d e8dVar) {
        int i;
        int i2 = 0;
        lt5 I0 = gl.I0(e8dVar, false);
        this.mSystemInsets = I0;
        ViewGroup viewGroup = this.listViewForSimpleGlass;
        if (viewGroup != null) {
            kqa kqaVar = this.simpleActionBar;
            if (kqaVar != null && kqaVar.getOccupyStatusBar()) {
                i = Math.max(this.mSystemInsets.b, gl.m);
            } else {
                i = this.mSystemInsets.b;
            }
            pg0.i(viewGroup, i, this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
        }
        if (this.navigationBarFadeView != null) {
            if (this.mSystemInsets.d < gl.M(40.0f)) {
                i2 = 8;
            }
            this.navigationBarFadeView.getLayoutParams().height = this.mSystemInsets.d;
            this.navigationBarFadeView.setVisibility(i2);
        }
        int i3 = I0.a;
        int i4 = I0.b;
        int i5 = I0.c;
        int i6 = I0.d;
        this.bottomInset = i6;
        onInsets(i3, i4, i5, i6);
        return e8d.b;
    }

    public void onPause() {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.E0 = false;
            aVar.W();
            r6 r6Var = aVar.F;
            if (r6Var != null) {
                int childCount = r6Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = r6Var.getChildAt(i);
                    if (childAt instanceof r7) {
                        ((r7) childAt).p();
                    }
                }
            }
        }
        tqa tqaVar = this.simpleMenuOverlay;
        if (tqaVar != null) {
            tqaVar.a(false);
        }
        this.isPaused = true;
        try {
            Dialog dialog = this.visibleDialog;
            if (dialog != null && dialog.isShowing() && dismissDialogOnPause(this.visibleDialog)) {
                this.visibleDialog.dismiss();
                this.visibleDialog = null;
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
        if (getLastStoryViewer() != null) {
            nhb lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.s1 = true;
            mhb mhbVar = lastStoryViewer.A0;
            if (mhbVar != null) {
                mhbVar.release(null);
                lastStoryViewer.A0 = null;
            }
            if (!hd6.a(lastStoryViewer.B0)) {
                ed6 ed6Var = lastStoryViewer.E0;
                if (ed6Var != null) {
                    ed6Var.e(0L, null);
                }
                dd6 dd6Var = lastStoryViewer.B0;
                if (dd6Var != null) {
                    if (dd6Var.n) {
                        dd6Var.d();
                    } else {
                        dd6Var.h();
                    }
                    lastStoryViewer.B0 = null;
                }
            }
            mj9 mj9Var = lastStoryViewer.u1;
            if (mj9Var != null) {
                mj9Var.b();
            }
            getLastStoryViewer().U();
        }
    }

    public void onRemoveFromParent() {
        ArrayList<kg0> arrayList = this.sheetsStack;
        if (arrayList != null && !arrayList.isEmpty()) {
            updateSheetsVisibility();
        }
    }

    public void onResume() {
        this.isPaused = false;
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.E0 = true;
            aVar.W();
        }
        if (getLastStoryViewer() != null) {
            nhb lastStoryViewer = getLastStoryViewer();
            lastStoryViewer.s1 = false;
            if (!o.u().W && lastStoryViewer.w() != null) {
                lastStoryViewer.w().c1(false);
            }
            mj9 mj9Var = lastStoryViewer.u1;
            if (mj9Var != null) {
                mj9Var.a(false);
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
        tb9 tb9Var;
        int i;
        View createView = createView(context);
        tb9 listViewForSimpleGlass = getListViewForSimpleGlass();
        h3a scrollViewForSimpleGlass = getScrollViewForSimpleGlass();
        if (listViewForSimpleGlass != null) {
            tb9Var = listViewForSimpleGlass;
        } else {
            tb9Var = scrollViewForSimpleGlass;
        }
        this.listViewForSimpleGlass = tb9Var;
        if (tb9Var != null && (createView instanceof FrameLayout)) {
            pg0 baseSimpleGlass = getBaseSimpleGlass();
            View view = this.simpleActionBar;
            if (view == null) {
                view = this.actionBar;
            }
            if (listViewForSimpleGlass != null) {
                baseSimpleGlass.j((FrameLayout) createView, listViewForSimpleGlass, view, this.resourceProvider);
            } else if (scrollViewForSimpleGlass != null) {
                FrameLayout frameLayout = (FrameLayout) createView;
                ysb ysbVar = this.resourceProvider;
                baseSimpleGlass.m = frameLayout;
                baseSimpleGlass.n = scrollViewForSimpleGlass;
                baseSimpleGlass.o = new og0(scrollViewForSimpleGlass, frameLayout, (byte) 0);
                k15 k15Var = baseSimpleGlass.a;
                k15Var.getClass();
                scrollViewForSimpleGlass.M.add(new e15(k15Var, scrollViewForSimpleGlass));
                f15 f15Var = new f15(k15Var);
                ArrayList arrayList = scrollViewForSimpleGlass.K;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    scrollViewForSimpleGlass.K = arrayList;
                }
                if (!arrayList.contains(f15Var)) {
                    scrollViewForSimpleGlass.K.add(f15Var);
                }
                scrollViewForSimpleGlass.setClipToPadding(false);
                baseSimpleGlass.l(frameLayout, view, ysbVar);
            }
            if (useFadeDrawableForActionBar() && view != null) {
                view.setBackground(baseSimpleGlass.b(view));
            }
            ViewGroup viewGroup = this.listViewForSimpleGlass;
            kqa kqaVar = this.simpleActionBar;
            if (kqaVar != null && kqaVar.getOccupyStatusBar()) {
                i = Math.max(this.mSystemInsets.b, gl.m);
            } else {
                i = this.mSystemInsets.b;
            }
            pg0.i(viewGroup, i, this.mSystemInsets.d, a.getCurrentActionBarHeight(), 0);
            if (drawEdgeNavigationBar()) {
                View view2 = new View(context);
                this.navigationBarFadeView = view2;
                view2.setBackground(baseSimpleGlass.d(view2));
                FrameLayout.LayoutParams e = uxe.e(-1, 0, 80);
                e.height = this.mSystemInsets.d;
                ((FrameLayout) createView).addView(this.navigationBarFadeView, e);
            }
        }
        onViewCreated(createView);
        return createView;
    }

    public boolean presentFragment(e eVar, boolean z, boolean z2) {
        xn5 xn5Var;
        if (allowPresentFragment() && (xn5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) xn5Var;
            actionBarLayout.getClass();
            un5 un5Var = new un5(eVar);
            un5Var.b = z;
            un5Var.c = z2;
            un5Var.d = true;
            un5Var.e = false;
            un5Var.f = null;
            if (actionBarLayout.R(un5Var)) {
                return true;
            }
        }
        return false;
    }

    public boolean presentFragmentAsPreview(e eVar) {
        xn5 xn5Var;
        if (allowPresentFragment() && (xn5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) xn5Var;
            actionBarLayout.getClass();
            un5 un5Var = new un5(eVar);
            un5Var.e = true;
            if (actionBarLayout.R(un5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean presentFragmentAsPreviewWithMenu(e eVar, ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        xn5 xn5Var;
        if (allowPresentFragment() && (xn5Var = this.parentLayout) != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) xn5Var;
            actionBarLayout.getClass();
            un5 un5Var = new un5(eVar);
            un5Var.e = true;
            un5Var.f = actionBarPopupWindow$ActionBarPopupWindowLayout;
            if (actionBarLayout.R(un5Var)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public void removeSelfFromStack(boolean z) {
        xn5 xn5Var;
        if (!this.isFinished && (xn5Var = this.parentLayout) != null) {
            Dialog dialog = this.parentDialog;
            if (dialog != null) {
                dialog.dismiss();
            } else {
                ((ActionBarLayout) xn5Var).c0(this, z);
            }
        }
    }

    public void removeSheet(kg0 kg0Var) {
        ArrayList<kg0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            return;
        }
        arrayList.remove(kg0Var);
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
        xn5 xn5Var = this.parentLayout;
        if (xn5Var != null) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) xn5Var;
            actionBarLayout.Y0 = true;
            Runnable runnable = actionBarLayout.e;
            if (runnable != null && actionBarLayout.d == null) {
                gl.r(runnable);
                actionBarLayout.e.run();
                actionBarLayout.e = null;
            }
        }
    }

    public void setBulletinDelegate(d21 d21Var) {
        this.bulletinDelegate = d21Var;
    }

    public void setCurrentAccount(int i) {
        if (this.fragmentView == null) {
            this.currentAccount = i;
        } else {
            qmb.g("trying to set current account when fragment UI already created");
        }
    }

    public void setFinishing(boolean z) {
        this.finishing = z;
    }

    public void setFragmentPanTranslationOffset(int i) {
        xn5 xn5Var = this.parentLayout;
        if (xn5Var != null) {
            xn5Var.setFragmentPanTranslationOffset(i);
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
        kqa kqaVar = this.simpleActionBar;
        if (kqaVar != null) {
            kqaVar.setOccupyStatusBar(!this.inPreviewMode);
        }
    }

    public void setKeyboardHeightFromParent(int i) {
        if (this.sheetsStack != null) {
            for (int i2 = 0; i2 < this.sheetsStack.size(); i2++) {
                kg0 kg0Var = this.sheetsStack.get(i2);
                if (kg0Var != null) {
                    kg0Var.g(i);
                }
            }
        }
    }

    public void setNavigationBarColor(int i) {
        boolean z;
        if (!isSupportEdgeToEdge()) {
            Activity parentActivity = getParentActivity();
            if (parentActivity instanceof LaunchActivity) {
                ((LaunchActivity) parentActivity).D0(i);
            } else if (parentActivity != null) {
                Window window = parentActivity.getWindow();
                if (Build.VERSION.SDK_INT >= 26 && window != null) {
                    window.getNavigationBarColor();
                }
            }
            if (gl.B(i) >= 0.721f) {
                z = true;
            } else {
                z = false;
            }
            gl.i3(parentActivity, z);
            xn5 xn5Var = this.parentLayout;
            if (xn5Var != null) {
                xn5Var.setNavigationBarColor(i);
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
            k15 k15Var = this.glassEngine;
            RectF rectF2 = k15Var.e;
            if (rectF == null) {
                if (!rectF2.isEmpty()) {
                    rectF2.setEmpty();
                    k15Var.f = true;
                }
            } else if (!rectF2.equals(rectF)) {
                rectF2.set(rectF);
                k15Var.f = true;
            }
            this.simpleGlass.j = runnable;
        }
    }

    public void setParentLayout(xn5 xn5Var) {
        boolean z;
        xn5 xn5Var2;
        boolean z2;
        ViewGroup viewGroup;
        if (this.parentLayout != xn5Var) {
            this.parentLayout = xn5Var;
            if (xn5Var != null && ((ActionBarLayout) xn5Var).f) {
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
                        ae4.g(e, true);
                    }
                }
                xn5 xn5Var3 = this.parentLayout;
                if (xn5Var3 != null && xn5Var3.getView().getContext() != this.fragmentView.getContext()) {
                    this.fragmentView = null;
                    clearSheets();
                }
            }
            if (this.actionBar != null) {
                xn5 xn5Var4 = this.parentLayout;
                if (xn5Var4 != null && xn5Var4.getView().getContext() != this.actionBar.getContext()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                a aVar = this.actionBar;
                if ((aVar.L || z2) && (viewGroup = (ViewGroup) aVar.getParent()) != null) {
                    try {
                        viewGroup.removeViewInLayout(this.actionBar);
                    } catch (Exception e2) {
                        ae4.g(e2, true);
                    }
                }
                if (z2) {
                    this.actionBar = null;
                }
            }
            if (this.simpleActionBar != null && (xn5Var2 = this.parentLayout) != null && xn5Var2.getView().getContext() != this.simpleActionBar.getContext()) {
                gl.C2(this.simpleActionBar);
                this.simpleActionBar = null;
            }
            if (this.parentLayout != null && useSimpleActionBar()) {
                if (this.simpleActionBar == null) {
                    kqa createSimpleActionBar = createSimpleActionBar(this.parentLayout.getView().getContext());
                    this.simpleActionBar = createSimpleActionBar;
                    createSimpleActionBar.setMenuOverlayProvider(new ig0(this, (byte) 0));
                    return;
                }
                return;
            }
            xn5 xn5Var5 = this.parentLayout;
            if (xn5Var5 != null && this.actionBar == null) {
                a createActionBar = createActionBar(xn5Var5.getView().getContext());
                this.actionBar = createActionBar;
                if (createActionBar != null) {
                    createActionBar.u0 = this;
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

    public void setPreviewDelegate(mg0 mg0Var) {
        this.previewDelegate = mg0Var;
    }

    public void setRemovingFromStack(boolean z) {
        this.removingFromStack = z;
    }

    public void setResourceProvider(ysb ysbVar) {
        this.resourceProvider = ysbVar;
    }

    public void setSimpleMenuOverlayHost(e eVar) {
        this.simpleMenuOverlayHost = eVar;
    }

    public void setTitleOverlayText(String str, int i, Runnable runnable) {
        a aVar = this.actionBar;
        if (aVar != null) {
            aVar.S(str, i, runnable);
        }
    }

    public void setTitleOverlayTextIfActionBarAttached(String str, int i, Runnable runnable) {
        a aVar = this.actionBar;
        if (aVar != null && aVar.L) {
            setTitleOverlayText(str, i, runnable);
        }
    }

    public void setVisibleDialog(Dialog dialog) {
        this.visibleDialog = dialog;
    }

    public void setupBulletinGlass(h31 h31Var) {
        float f;
        l21 l21Var = h31Var.e;
        if (this.simpleGlass != null && this.fragmentView != null && l21Var != null && l21Var.canHaveGlassBackground()) {
            final ul0 c = this.simpleGlass.c.c(l21Var, null, false);
            c.q(hzd.c(getResourceProvider()));
            if (h31Var.l) {
                f = 24.0f;
            } else {
                f = 16.0f;
            }
            c.s(gl.M(f));
            l21Var.setGlassBackground(c, new Runnable() {
                @Override
                public final void run() {
                    k15 k15Var = e.this.glassEngine;
                    ArrayList arrayList = k15Var.c;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (((j15) arrayList.get(size)).b == c && ((j15) arrayList.remove(size)).i) {
                            k15Var.f = true;
                        }
                    }
                }
            });
        }
    }

    public boolean shouldOverrideSlideTransition(boolean z, boolean z2) {
        return false;
    }

    public xn5[] showAsSheet(e eVar, lg0 lg0Var) {
        if (getParentActivity() == null) {
            return null;
        }
        xn5[] xn5VarArr = {new rn5(getParentActivity(), new m0(r7, (byte) 29))};
        xn5VarArr[0].setIsSheet(true);
        LaunchActivity.H1.Q.add(xn5VarArr[0]);
        eVar.onTransitionAnimationStart(true, false);
        d dVar = new d(getParentActivity(), eVar.getResourceProvider(), lg0Var, xn5VarArr, eVar, r7);
        yx0[] yx0VarArr = {dVar};
        if (lg0Var != null) {
            dVar.n0(false);
            yx0VarArr[0].T0 = lg0Var.a;
        }
        yx0 yx0Var = yx0VarArr[0];
        eVar.parentDialog = yx0Var;
        yx0Var.Q0 = true;
        yx0Var.show();
        return xn5VarArr;
    }

    public Dialog showDialog(Dialog dialog, boolean z, DialogInterface.OnDismissListener onDismissListener) {
        xn5 xn5Var;
        if (dialog != null && (xn5Var = this.parentLayout) != null && !((ActionBarLayout) xn5Var).z()) {
            ActionBarLayout actionBarLayout = (ActionBarLayout) this.parentLayout;
            if (!actionBarLayout.R && (z || !actionBarLayout.h())) {
                ArrayList<kg0> arrayList = this.sheetsStack;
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
                    ae4.g(e, true);
                }
                try {
                    this.visibleDialog = dialog;
                    dialog.setCanceledOnTouchOutside(true);
                    this.visibleDialog.setOnDismissListener(new ff(this, onDismissListener, (byte) 2));
                    this.visibleDialog.show();
                    return this.visibleDialog;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                }
            }
        }
        return null;
    }

    public void startActivityForResult(Intent intent, int i) {
        ActionBarLayout actionBarLayout;
        Activity activity;
        xn5 xn5Var = this.parentLayout;
        if (xn5Var != null && (activity = (actionBarLayout = (ActionBarLayout) xn5Var).R0) != null) {
            if (actionBarLayout.a0) {
                AnimatorSet animatorSet = actionBarLayout.L;
                if (animatorSet != null) {
                    animatorSet.cancel();
                    actionBarLayout.L = null;
                }
                if (actionBarLayout.F0 != null) {
                    actionBarLayout.I();
                } else if (actionBarLayout.G0 != null) {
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
                kg0 kg0Var = this.sheetsStack.get(i);
                boolean z = true;
                if (i != this.sheetsStack.size() - 1 || !this.isFullyVisible) {
                    z = false;
                }
                kg0Var.b(z);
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

    public void addThemeColorKeys(HashSet<Integer> hashSet) {
    }

    public void onBottomSheetCreated() {
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public void onDialogDismiss(Dialog dialog) {
    }

    public void onFragmentClosed() {
    }

    public void onLowMemory() {
    }

    public void onPanTransitionEnd() {
    }

    public void onPanTransitionStart() {
    }

    public void onPanTranslationUpdate(float f) {
    }

    public void onPreviewOpenAnimationEnd() {
    }

    public void onThemeColorsChanged() {
    }

    public void onUserLeaveHint() {
    }

    public void restoreSelfArgs(Bundle bundle) {
    }

    public void saveKeyboardPositionBeforeTransition() {
    }

    public void saveSelfArgs(Bundle bundle) {
    }

    public void setPreviewOpenedProgress(float f) {
    }

    public void setPreviewReplaceProgress(float f) {
    }

    public boolean finishFragment(boolean z) {
        xn5 xn5Var;
        if (this.isFinished || (xn5Var = this.parentLayout) == null) {
            return false;
        }
        this.finishing = true;
        ((ActionBarLayout) xn5Var).j(z, false);
        return true;
    }

    public boolean presentFragment(e eVar, boolean z) {
        xn5 xn5Var;
        return allowPresentFragment() && (xn5Var = this.parentLayout) != null && ((ActionBarLayout) xn5Var).T(eVar, z);
    }

    public boolean presentFragment(e eVar) {
        xn5 xn5Var;
        return allowPresentFragment() && (xn5Var = this.parentLayout) != null && ((ActionBarLayout) xn5Var).S(eVar);
    }

    public boolean presentFragment(un5 un5Var) {
        xn5 xn5Var;
        return allowPresentFragment() && (xn5Var = this.parentLayout) != null && ((ActionBarLayout) xn5Var).R(un5Var);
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

    public nhb getOrCreateStoryViewer() {
        ArrayList<kg0> arrayList = this.sheetsStack;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.sheetsStack = arrayList;
        }
        nhb nhbVar = (arrayList.isEmpty() || !(m00.g(1, this.sheetsStack) instanceof nhb)) ? null : (nhb) m00.g(1, this.sheetsStack);
        if (nhbVar == null) {
            nhbVar = new nhb(this);
            xn5 xn5Var = this.parentLayout;
            if (xn5Var != null && ((ActionBarLayout) xn5Var).b) {
                nhbVar.r1 = true;
            }
            this.sheetsStack.add(nhbVar);
            updateSheetsVisibility();
        }
        return nhbVar;
    }

    public xn5[] showAsSheet(e eVar) {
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
