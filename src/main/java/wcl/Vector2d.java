package wcl;

/* Этот скрипт сгенерирован Woowzsite для WCL */

/**
 * Класс содержащий в себе 2 данных типа double
 */
public class Vector2d {

	/* Данные */

	/** Первые данные */
	public double x;
	/** Вторые данные */
	public double y;

	/* Создание класса */

	/** Создаёт Vector2d */
	public Vector2d(){}
	/**
	 * Создаёт Vector2d с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector2d(float x){ Set(x) }
	/**
	 * Создаёт Vector2d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2d(float x, float y){ Set(x, y) }

	/**
	 * Создаёт Vector2d с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector2d(double x){ Set(x) }
	/**
	 * Создаёт Vector2d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2d(double x, double y){ Set(x, y) }

	/**
	 * Создаёт Vector2d с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector2d(int x){ Set(x) }
	/**
	 * Создаёт Vector2d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2d(int x, int y){ Set(x, y) }

	/**
	 * Создаёт Vector2d с указанными {@code 1} данными
	 * @param x Первые данные
	 */
	public Vector2d(long x){ Set(x) }
	/**
	 * Создаёт Vector2d с указанными {@code 2} данными
	 * @param x Первые данные
	 * @param y Вторые данные
	 */
	public Vector2d(long x, long y){ Set(x, y) }

	/* Назначение данных */

	/**
	 * Устанавливает Vector2d все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2d Set(float v1){ this.x = (double)v1;this.y = (double)v1; return this; }
	/**
	 * Устанавливает Vector2d все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @return Результат
 	 */
	public Vector2d Set(float v1, float v2){ this.x = (double)v1; this.y = (double)v2; return this; }

	/**
	 * Устанавливает Vector2d все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2d Set(double v1){ this.x = v1;this.y = v1; return this; }
	/**
	 * Устанавливает Vector2d все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @return Результат
 	 */
	public Vector2d Set(double v1, double v2){ this.x = v1; this.y = v2; return this; }

	/**
	 * Устанавливает Vector2d все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2d Set(int v1){ this.x = (double)v1;this.y = (double)v1; return this; }
	/**
	 * Устанавливает Vector2d все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @return Результат
 	 */
	public Vector2d Set(int v1, int v2){ this.x = (double)v1; this.y = (double)v2; return this; }

	/**
	 * Устанавливает Vector2d все {@code 1} данных, и остальные последним данным
	 * @param v1 Первые данные, заменяет оставшиеся 
	 * @return Результат
 	 */
	public Vector2d Set(long v1){ this.x = (double)v1;this.y = (double)v1; return this; }
	/**
	 * Устанавливает Vector2d все {@code 2} данных, и остальные последним данным
	 * @param v1 Первые данные 
	 * @param v2 Вторые данные 
	 * @return Результат
 	 */
	public Vector2d Set(long v1, long v2){ this.x = (double)v1; this.y = (double)v2; return this; }

		/**
		 * Копирует данные из Vector2f в Vector2d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2d Set(Vector2f v){ Set((double)v.x, (double)v.y); return this; }
		/**
		 * Копирует данные из Vector3f в Vector2d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2d Set(Vector3f v){ Set((double)v.x, (double)v.y); return this; }
		/**
		 * Копирует данные из Vector4f в Vector2d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2d Set(Vector4f v){ Set((double)v.x, (double)v.y); return this; }
		/**
		 * Копирует данные из Vector2d в Vector2d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2d Set(Vector2d v){ Set(v.x, v.y); return this; }
		/**
		 * Копирует данные из Vector3d в Vector2d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2d Set(Vector3d v){ Set(v.x, v.y); return this; }
		/**
		 * Копирует данные из Vector4d в Vector2d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2d Set(Vector4d v){ Set(v.x, v.y); return this; }
		/**
		 * Копирует данные из Vector2i в Vector2d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2d Set(Vector2i v){ Set((double)v.x, (double)v.y); return this; }
		/**
		 * Копирует данные из Vector3i в Vector2d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2d Set(Vector3i v){ Set((double)v.x, (double)v.y); return this; }
		/**
		 * Копирует данные из Vector4i в Vector2d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2d Set(Vector4i v){ Set((double)v.x, (double)v.y); return this; }
		/**
		 * Копирует данные из Vector2l в Vector2d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2d Set(Vector2l v){ Set((double)v.x, (double)v.y); return this; }
		/**
		 * Копирует данные из Vector3l в Vector2d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2d Set(Vector3l v){ Set((double)v.x, (double)v.y); return this; }
		/**
		 * Копирует данные из Vector4l в Vector2d
		 * @param v Откуда копировать
		 * @return Результат
		 */
		public Vector2d Set(Vector4l v){ Set((double)v.x, (double)v.y); return this; }
}