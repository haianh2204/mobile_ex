package com.example.inventory

import android.content.Context.INPUT_METHOD_SERVICE
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.inventory.data.Item
import com.example.inventory.databinding.FragmentAddItemBinding

class AddItemFragment : Fragment() {

    // Khởi tạo ViewModel dùng chung với Activity để chia sẻ dữ liệu [cite: 1521, 1522]
    private val viewModel: InventoryViewModel by activityViewModels {
        InventoryViewModelFactory(
            (activity?.application as InventoryApplication).database.itemDao()
        )
    }

    private val navigationArgs: ItemDetailFragmentArgs by navArgs()

    // Khai báo thực thể Item (sẽ dùng khi cập nhật sản phẩm) [cite: 1533]
    lateinit var item: Item

    private var _binding: FragmentAddItemBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentAddItemBinding.inflate(inflater, container, false)
        return binding.root
    }

    /**
     * Kiểm tra xem các ô nhập liệu có trống hay không thông qua ViewModel [cite: 1547, 1551]
     */
    private fun isEntryValid(): Boolean {
        return viewModel.isEntryValid(
            binding.itemName.text.toString(),
            binding.itemPrice.text.toString(),
            binding.itemCount.text.toString()
        )
    }

    /**
     * Thêm sản phẩm mới và điều hướng quay lại màn hình danh sách [cite: 1557, 1563]
     */
    private fun addNewItem() {
        if (isEntryValid()) {
            viewModel.addNewItem(
                binding.itemName.text.toString(),
                binding.itemPrice.text.toString(),
                binding.itemCount.text.toString()
            )
            // Điều hướng quay lại ItemListFragment [cite: 1573, 1577]
            val action = AddItemFragmentDirections.actionAddItemFragmentToItemListFragment()
            findNavController().navigate(action)
        }
    }

    /**
     * Thiết lập sự kiện sau khi giao diện đã được tạo [cite: 1593]
     */
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        // Lắng nghe sự kiện nhấn nút SAVE [cite: 1594, 1597]
        binding.saveAction.setOnClickListener {
            addNewItem()
        }
    }

    /**
     * Giải phóng binding và ẩn bàn phím khi Fragment bị hủy [cite: 665, 667]
     */
    override fun onDestroyView() {
        super.onDestroyView()
        // Ẩn bàn phím mềm
        val inputMethodManager = requireActivity().getSystemService(INPUT_METHOD_SERVICE) as
                InputMethodManager
        inputMethodManager.hideSoftInputFromWindow(requireActivity().currentFocus?.windowToken, 0)
        _binding = null
    }
}