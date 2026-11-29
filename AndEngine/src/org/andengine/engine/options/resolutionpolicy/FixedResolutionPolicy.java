package org.andengine.engine.options.resolutionpolicy;

import org.andengine.opengl.view.RenderSurfaceView;

import android.view.View.MeasureSpec;

/**
 * (c) 2010 Nicolas Gramlich 
 * (c) 2011 Zynga Inc.
 * 
 * @author Nicolas Gramlich
 * @since 11:23:00 - 29.03.2010
 */
public class FixedResolutionPolicy extends BaseResolutionPolicy {
	// ===========================================================
	// Constants
	// ===========================================================

	// ===========================================================
	// Fields
	// ===========================================================

	private final float mWidth;
	private final float mHeight;
	private float mCurrentWidth;
	private float mCurrentHeight;
	private float mCurrentOffsetX;
	private float mCurrentOffsetX2;
	private float mCurrentOffsetY2;
	private float mCurrentOffsetY;

	// ===========================================================
	// Constructors
	// ===========================================================

	public FixedResolutionPolicy(final float pWidth, final float pHeight) {
		this.mWidth = pWidth;
		this.mHeight = pHeight;
	}

	// ===========================================================
	// Getter & Setter
	// ===========================================================

	// ===========================================================
	// Methods for/from SuperClass/Interfaces
	// ===========================================================

	@Override
	public void onMeasure(final RenderSurfaceView pRenderSurfaceView, final int pWidthMeasureSpec, final int pHeightMeasureSpec) {
		BaseResolutionPolicy.throwOnNotMeasureSpecEXACTLY(pWidthMeasureSpec, pHeightMeasureSpec);

		final int specWidth = MeasureSpec.getSize(pWidthMeasureSpec);
		final int specHeight = MeasureSpec.getSize(pHeightMeasureSpec);

		final float desiredRatio = this.mWidth / this.mHeight;
		final float realRatio = (float)specWidth / specHeight;

		final float scaleRatio;
		final float resultWidth;
		final float resultHeight;
		if(realRatio < desiredRatio) {
			resultWidth = specHeight * desiredRatio;
			resultHeight = specHeight;
			scaleRatio = this.mHeight / resultHeight;
		} else {
			resultHeight = specWidth / desiredRatio;
			resultWidth = specWidth;
			scaleRatio = this.mWidth / resultWidth;
		}

		this.mCurrentWidth = specWidth * scaleRatio;
		this.mCurrentHeight = specHeight * scaleRatio;
		this.mCurrentOffsetX = (this.mWidth - this.mCurrentWidth) / 2;
		this.mCurrentOffsetX2 = this.mCurrentWidth + this.mCurrentOffsetX;
		this.mCurrentOffsetY = (this.mHeight - this.mCurrentHeight) / 2;
		this.mCurrentOffsetY2 = this.mCurrentHeight + this.mCurrentOffsetY;

		pRenderSurfaceView.setMeasuredDimensionProxy((int)resultWidth, (int)resultHeight);
	}

	// ===========================================================
	// Methods
	// ===========================================================

	// ===========================================================
	// Inner and Anonymous Classes
	// ===========================================================
}
