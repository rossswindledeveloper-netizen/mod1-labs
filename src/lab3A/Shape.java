package lab3A;

import java.awt.Color;


public class Shape {
	private Color color;
	public int x, y, w, h;
	private int dirX, dirY;
	private int splitCooldown = 0;
	private ShapeType shapeType;
	
	public static int worldW;
	public static int worldH;
	
	public int getDirX() {
		return dirX;
	}
	
	public int getDirY() {
		return dirY;
	}
	
	public ShapeType getShapeType() {
		return shapeType;
	}
	
	public Color getColor() {
		return color;
	}
	
	public static void setWorld(int w, int h) {
		worldW = w;
		worldH = h;
	}
	
	public Shape (int x, int y, int w, int h, int dirX, int dirY, Color color, ShapeType shapeType) {
		this.x = x;
		this.y = y;
		this.w = w;
		this.h = h;
		this.dirX = dirX;
		this.dirY = dirY;
		this.color = color;
		this.shapeType = shapeType;
	}
	
	public Shape (int x, int y, int w, int h) {
		this(x,y,w,h,10,10, Color.blue, ShapeType.Oval);
	}
	
	public Shape (int x, int y, int w, int dirX, int dirY) {
		this(x, y, w, w, dirX, dirY, Color.BLACK, ShapeType.Oval);
	}

	public boolean move() {
		boolean hitWall = false;
		if (splitCooldown > 0) {
			splitCooldown -= 1;
		}
		x += dirX;
		y += dirY;
		
		if (x < 0) {
			x = 0;
			dirX = -dirX;
			int randomY = 5 + (int)(Math.random()*6);
			if (Math.random() < 0.5) {
				randomY = -randomY;
			}
			dirY = randomY;
			hitWall = true;
		}
		if (x+w > worldW) {
			x = worldW - w;
			dirX = -dirX;
			int randomY = 5 + (int)(Math.random()*6);
			if (Math.random() < 0.5) {
				randomY = -randomY;
			}
			dirY = randomY;
			hitWall = true;
			
		}
		
		if (y < 0) {
			y = 0;
			dirY = -dirY;
			int randomX = 5 + (int)(Math.random()*6);
			if (Math.random() < 0.5) {
				randomX = -randomX;
			}
			dirX = randomX;
			
			hitWall = true;
		}
		if (y+h > worldH) {
			y = worldH - h;
			dirY = -dirY;
			int randomX = 5 + (int)(Math.random()*6);
			if (Math.random() < 0.5) {
				randomX = -randomX;
			}
			dirX = randomX;
			hitWall = true;
		}
		return hitWall;
	}
	
	public boolean cansplit() {
		if (splitCooldown == 0) {
			return true;
		} else {
			return false;
		}
	}
	
	public void startsplitcooldown() {
		splitCooldown = 10;
	}
}
