import { useState, useEffect } from 'react';
import { Truck, Plane, Navigation, CheckCircle2, Package, MapPin, User, Info } from 'lucide-react';

const API_BASE_URL = 'http://localhost:8080/api/v1';

function App() {
    const [costBreakdown, setCostBreakdown] = useState(null);
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState(null);

    // Form State
    const [sellerId, setSellerId] = useState('1'); // Nestle Seller 
    const [customerId, setCustomerId] = useState('123'); // Shree Kirana Store
    const [productId, setProductId] = useState('456'); // Maggie 500g
    const [deliverySpeed, setDeliverySpeed] = useState('STANDARD');

    const handleCalculate = async (e) => {
        e.preventDefault();
        setLoading(true);
        setError(null);
        setCostBreakdown(null);

        try {
            const response = await fetch(`${API_BASE_URL}/shipping-charge/calculate`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify({
                    sellerId: parseInt(sellerId),
                    customerId: parseInt(customerId),
                    productId: parseInt(productId),
                    deliverySpeed,
                }),
            });

            if (!response.ok) {
                const errData = await response.json();
                throw new Error(errData.message || 'Failed to calculate shipping charge');
            }

            const data = await response.json();
            setCostBreakdown(data);
        } catch (err) {
            setError(err.message);
        } finally {
            setLoading(false);
        }
    };

    const TransportIcon = ({ mode, className }) => {
        if (mode === 'Aeroplane') return <Plane className={className} />;
        if (mode === 'Truck') return <Truck className={className} />;
        return <Navigation className={className} />; // Mini Van fallback
    };

    return (
        <div className="min-h-screen bg-gradient-to-br from-kirana-50 via-white to-kirana-100 py-12 px-4 sm:px-6 lg:px-8">
            <div className="max-w-5xl mx-auto space-y-8">

                {/* Header */}
                <div className="text-center space-y-2">
                    <div className="inline-flex items-center justify-center p-3 bg-kirana-600 rounded-full shadow-lg mb-4 shadow-kirana-500/30">
                        <Package className="w-8 h-8 text-white" />
                    </div>
                    <h1 className="text-4xl font-extrabold text-gray-900 tracking-tight">
                        Shipping Estimator <span className="text-kirana-600">Pro</span>
                    </h1>
                    <p className="text-lg text-gray-500 max-w-2xl mx-auto font-medium">
                        Instantly calculate B2B logistics costs with smart routing and dynamic pricing.
                    </p>
                </div>

                <div className="grid grid-cols-1 lg:grid-cols-12 gap-8 items-start">

                    {/* Form Section */}
                    <div className="lg:col-span-5 glass-panel p-8">
                        <h2 className="text-2xl font-bold text-gray-800 mb-6 flex items-center">
                            <Navigation className="w-6 h-6 mr-2 text-kirana-500" />
                            Configure Shipment
                        </h2>

                        <form onSubmit={handleCalculate} className="space-y-5">

                            <div className="space-y-1">
                                <label className="block text-sm font-semibold text-gray-700">Select Seller</label>
                                <div className="relative">
                                    <div className="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
                                        <User className="h-5 w-5 text-gray-400" />
                                    </div>
                                    <select
                                        value={sellerId}
                                        onChange={(e) => setSellerId(e.target.value)}
                                        className="block w-full pl-10 pr-3 py-3 border border-gray-200 rounded-xl focus:ring-2 focus:ring-kirana-500 focus:border-transparent bg-white shadow-sm transition-all"
                                    >
                                        <option value="1">Nestle Seller</option>
                                        <option value="2">Rice Seller</option>
                                        <option value="3">Sugar Seller</option>
                                    </select>
                                </div>
                            </div>

                            <div className="space-y-1">
                                <label className="block text-sm font-semibold text-gray-700">Select Customer (Kirana)</label>
                                <div className="relative">
                                    <div className="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
                                        <MapPin className="h-5 w-5 text-gray-400" />
                                    </div>
                                    <select
                                        value={customerId}
                                        onChange={(e) => setCustomerId(e.target.value)}
                                        className="block w-full pl-10 pr-3 py-3 border border-gray-200 rounded-xl focus:ring-2 focus:ring-kirana-500 focus:border-transparent bg-white shadow-sm transition-all"
                                    >
                                        <option value="123">Shree Kirana Store (Cust-123)</option>
                                        <option value="124">Andheri Mini Mart (Cust-124)</option>
                                    </select>
                                </div>
                            </div>

                            <div className="space-y-1">
                                <label className="block text-sm font-semibold text-gray-700">Select Product</label>
                                <div className="relative">
                                    <div className="absolute inset-y-0 left-0 pl-3 flex items-center pointer-events-none">
                                        <Package className="h-5 w-5 text-gray-400" />
                                    </div>
                                    <select
                                        value={productId}
                                        onChange={(e) => setProductId(e.target.value)}
                                        className="block w-full pl-10 pr-3 py-3 border border-gray-200 rounded-xl focus:ring-2 focus:ring-kirana-500 focus:border-transparent bg-white shadow-sm transition-all"
                                    >
                                        <option value="456">Maggie 500g Packet</option>
                                        <option value="457">Rice Bag 10Kg</option>
                                        <option value="458">Sugar Bag 25kg</option>
                                    </select>
                                </div>
                            </div>

                            <div className="space-y-3 pt-2">
                                <label className="block text-sm font-semibold text-gray-700">Delivery Speed</label>
                                <div className="grid grid-cols-2 gap-4">
                                    <label className={`
                    relative flex flex-col items-center justify-center p-4 border-2 rounded-xl cursor-pointer transition-all
                    ${deliverySpeed === 'STANDARD' ? 'border-kirana-500 bg-kirana-50 text-kirana-700' : 'border-gray-200 hover:border-kirana-200 bg-white'}
                  `}>
                                        <input
                                            type="radio"
                                            className="sr-only"
                                            name="delivery"
                                            value="STANDARD"
                                            checked={deliverySpeed === 'STANDARD'}
                                            onChange={(e) => setDeliverySpeed(e.target.value)}
                                        />
                                        <Truck className="w-6 h-6 mb-2" />
                                        <span className="font-bold text-sm">Standard</span>
                                        <span className="text-xs opacity-70 mt-1">Base ~ ₹10</span>
                                    </label>

                                    <label className={`
                    relative flex flex-col items-center justify-center p-4 border-2 rounded-xl cursor-pointer transition-all
                    ${deliverySpeed === 'EXPRESS' ? 'border-kirana-500 bg-kirana-50 text-kirana-700' : 'border-gray-200 hover:border-kirana-200 bg-white'}
                  `}>
                                        <input
                                            type="radio"
                                            className="sr-only"
                                            name="delivery"
                                            value="EXPRESS"
                                            checked={deliverySpeed === 'EXPRESS'}
                                            onChange={(e) => setDeliverySpeed(e.target.value)}
                                        />
                                        <Plane className="w-6 h-6 mb-2" />
                                        <span className="font-bold text-sm">Express</span>
                                        <span className="text-xs opacity-70 mt-1">₹1.2 / kg extra</span>
                                    </label>
                                </div>
                            </div>

                            <button
                                type="submit"
                                disabled={loading}
                                className="w-full mt-6 bg-kirana-600 hover:bg-kirana-700 text-white font-bold py-4 px-8 rounded-xl shadow-lg hover:shadow-xl transition-all disabled:opacity-70 disabled:cursor-not-allowed flex justify-center items-center group relative overflow-hidden"
                            >
                                <span className="relative z-10 flex items-center">
                                    {loading ? (
                                        <svg className="animate-spin -ml-1 mr-3 h-5 w-5 text-white" xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24">
                                            <circle className="opacity-25" cx="12" cy="12" r="10" stroke="currentColor" strokeWidth="4"></circle>
                                            <path className="opacity-75" fill="currentColor" d="M4 12a8 8 0 018-8V0C5.373 0 0 5.373 0 12h4zm2 5.291A7.962 7.962 0 014 12H0c0 3.042 1.135 5.824 3 7.938l3-2.647z"></path>
                                        </svg>
                                    ) : (
                                        'Calculate Shipping Cost'
                                    )}
                                </span>
                                <div className="absolute inset-0 h-full w-full bg-kirana-500 transform scale-x-0 group-hover:scale-x-100 transition-transform origin-left ease-out duration-300"></div>
                            </button>

                            {error && (
                                <div className="mt-4 p-4 bg-red-50 text-red-700 border border-red-200 rounded-xl flex items-start text-sm">
                                    <Info className="w-5 h-5 mr-2 flex-shrink-0 mt-0.5" />
                                    <p>{error}</p>
                                </div>
                            )}
                        </form>
                    </div>

                    {/* Results Section */}
                    <div className="lg:col-span-7">
                        {costBreakdown ? (
                            <div className="glass-panel p-8 animate-in fade-in slide-in-from-bottom-8 duration-500">
                                <div className="flex items-center justify-between mb-8 pb-6 border-b border-gray-100">
                                    <div>
                                        <h2 className="text-3xl font-extrabold text-gray-900">₹{costBreakdown.shippingCharge.toFixed(2)}</h2>
                                        <p className="text-gray-500 font-medium">Total Estimated Cost</p>
                                    </div>
                                    <div className="p-3 bg-green-50 rounded-full">
                                        <CheckCircle2 className="w-8 h-8 text-success" />
                                    </div>
                                </div>

                                <div className="grid grid-cols-1 gap-6 mb-8">
                                    <div className="bg-gray-50 rounded-xl p-5 border border-gray-100">
                                        <div className="text-sm text-gray-500 font-medium mb-1">Nearest Warehouse Selected</div>
                                        <div className="text-lg font-bold text-gray-900">Warehouse ID: {costBreakdown.nearestWarehouse.warehouseId}</div>
                                        <div className="text-xs text-gray-400 mt-1">Lat: {costBreakdown.nearestWarehouse.warehouseLocation.lat}, Lng: {costBreakdown.nearestWarehouse.warehouseLocation.lng}</div>
                                    </div>
                                </div>

                                <div className="space-y-4">
                                    <h3 className="font-bold text-gray-800 border-b border-gray-100 pb-2">Cost Breakdown</h3>

                                    <div className="flex justify-between items-center text-lg pt-3 font-bold mt-2">
                                        <span className="text-gray-900">Final Total</span>
                                        <span className="text-kirana-600">₹{costBreakdown.shippingCharge.toFixed(2)}</span>
                                    </div>
                                </div>
                            </div>
                        ) : (
                            <div className="glass-panel p-12 flex flex-col items-center justify-center text-center h-full min-h-[400px] border-dashed border-2 border-gray-200 bg-white/50">
                                <div className="w-20 h-20 bg-kirana-50 rounded-full flex items-center justify-center mb-6">
                                    <Package className="w-10 h-10 text-kirana-300" />
                                </div>
                                <h3 className="text-xl font-bold text-gray-700 mb-2">No Estimate Yet</h3>
                                <p className="text-gray-500 max-w-sm">
                                    Select your seller, customer location, and product details on the left, then click calculate to see an instant intelligent cost breakdown.
                                </p>
                            </div>
                        )}
                    </div>

                </div>
            </div>
        </div>
    );
}

export default App;
